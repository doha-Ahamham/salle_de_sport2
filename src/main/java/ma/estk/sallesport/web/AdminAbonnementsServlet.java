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

import ma.estk.sallesport.model.Abonnement;
import ma.estk.sallesport.service.Abonnementservices;
import ma.estk.sallesport.service.Membresservices;

@WebServlet("/admin/abonnements")
public class AdminAbonnementsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Abonnementservices abonnementservices = new Abonnementservices();
    private Membresservices membresservices = new Membresservices();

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
            request.setAttribute("abonnements", abonnementservices.afficherTous());
            request.setAttribute("membres", membresservices.afficherTous()); // تأكد من اسم الدالة في Membresservices
            request.getRequestDispatcher("/WEB-INF/admin-abonnements.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Erreur lors du chargement des abonnements", e);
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
                int id = Integer.parseInt(request.getParameter("idabonnement"));
                abonnementservices.supprimer(id);
                session.setAttribute("succes", "Abonnement supprimé avec succès.");
                response.sendRedirect(request.getContextPath() + "/admin/abonnements");
                return;
            }

            String type = request.getParameter("type");
            String prixStr = request.getParameter("prix");
            String dateDebutStr = request.getParameter("datedebut");
            String dateFinStr = request.getParameter("datefin");
            String idMembreStr = request.getParameter("idmembres");

            if (type == null || type.isBlank() || prixStr == null || prixStr.isEmpty() ||
                dateDebutStr == null || dateDebutStr.isEmpty() || dateFinStr == null || dateFinStr.isEmpty() ||
                idMembreStr == null || idMembreStr.isEmpty()) {
                throw new IllegalArgumentException("Tous les champs sont obligatoires.");
            }

            Abonnement a = new Abonnement();
            a.setType(type);
            a.setPrix(Double.parseDouble(prixStr));
            a.setDatedebut(LocalDate.parse(dateDebutStr));
            a.setDatefin(LocalDate.parse(dateFinStr));
            a.setIdmembres(Integer.parseInt(idMembreStr));

            abonnementservices.ajouter(a);
            session.setAttribute("succes", "Abonnement ajouté avec succès !");
            response.sendRedirect(request.getContextPath() + "/admin/abonnements");

        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("type", request.getParameter("type"));
            request.setAttribute("prix", request.getParameter("prix"));
            request.setAttribute("datedebut", request.getParameter("datedebut"));
            request.setAttribute("datefin", request.getParameter("datefin"));
            request.setAttribute("idmembresForm", request.getParameter("idmembres"));
            doGet(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
