package ma.estk.sallesport.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;

import ma.estk.sallesport.model.Seance;
import ma.estk.sallesport.service.Coachservices;
import ma.estk.sallesport.service.Seanceservices;

@WebServlet("/admin/seances")
public class AdminSeancesServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Seanceservices seanceservices = new Seanceservices();
    private Coachservices coachservices = new Coachservices();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("compte") == null || 
            !"ADMIN".equalsIgnoreCase((String) session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
         
            String motCle = request.getParameter("motCle");
            String idCoachStr = request.getParameter("idCoach");
            Integer idCoach = (idCoachStr != null && !idCoachStr.isEmpty()) ? Integer.parseInt(idCoachStr) : null;

            request.setAttribute("seances", seanceservices.rechercher(motCle, idCoach));
            request.setAttribute("coachs", coachservices.afficherTous());
            request.setAttribute("motCle", motCle);
            request.setAttribute("idCoachSelectionne", idCoach);

            request.getRequestDispatcher("/WEB-INF/admin-seances.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Erreur lors du chargement des séances", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || !"ADMIN".equalsIgnoreCase((String) session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");

        try {
            if ("supprimer".equals(action)) {
                int id = Integer.parseInt(request.getParameter("idseance"));
                seanceservices.supprimer(id);
                session.setAttribute("succes", "Séance supprimée avec succès.");
                response.sendRedirect(request.getContextPath() + "/admin/seances");
                return;
            }

            
            Seance s = new Seance();
            s.setNomseance(request.getParameter("nomseance"));
            s.setDescription(request.getParameter("description"));
            
            String dateStr = request.getParameter("date");
            String hDebutStr = request.getParameter("heuredebut");
            String hFinStr = request.getParameter("heurefin");
            String capStr = request.getParameter("capacite");
            String coachStr = request.getParameter("idcoach");

            if (s.getNomseance() == null || s.getNomseance().isBlank() ||
                dateStr == null || dateStr.isEmpty() || hDebutStr == null || hDebutStr.isEmpty() ||
                hFinStr == null || hFinStr.isEmpty() || capStr == null || capStr.isEmpty()) {
                throw new IllegalArgumentException("Tous les champs obligatoires doivent être remplis.");
            }

            s.setDate(LocalDate.parse(dateStr));
            s.setHeuredebut(LocalTime.parse(hDebutStr));
            s.setHeurefin(LocalTime.parse(hFinStr));
            s.setCapacite(Integer.parseInt(capStr));
            s.setIdcoach((coachStr == null || coachStr.isEmpty()) ? null : Integer.parseInt(coachStr));

            seanceservices.ajouter(s);
            session.setAttribute("succes", "Séance ajoutée avec succès !");
            response.sendRedirect(request.getContextPath() + "/admin/seances");

        } catch (IllegalArgumentException e) {
        
            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("nomseance", request.getParameter("nomseance"));
            request.setAttribute("description", request.getParameter("description"));
            request.setAttribute("date", request.getParameter("date"));
            request.setAttribute("heuredebut", request.getParameter("heuredebut"));
            request.setAttribute("heurefin", request.getParameter("heurefin"));
            request.setAttribute("capacite", request.getParameter("capacite"));
            request.setAttribute("idcoachForm", request.getParameter("idcoach"));
            doGet(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
