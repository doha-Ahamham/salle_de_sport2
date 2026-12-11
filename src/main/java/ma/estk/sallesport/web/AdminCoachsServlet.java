package ma.estk.sallesport.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

import ma.estk.sallesport.model.Coach;
import ma.estk.sallesport.service.Coachservices;

@WebServlet("/admin/coachs")
public class AdminCoachsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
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
            request.setAttribute("coachs", coachservices.afficherTous());
            request.getRequestDispatcher("/WEB-INF/admin-coachs.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Erreur lors du chargement des coachs", e);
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
                int id = Integer.parseInt(request.getParameter("idcoach"));
                coachservices.supprimer(id);
                session.setAttribute("succes", "Coach supprimé avec succès.");
                response.sendRedirect(request.getContextPath() + "/admin/coachs");
                return;
            }

            Coach c = new Coach();
            c.setNom(request.getParameter("nom"));
            c.setPrenom(request.getParameter("prenom"));
            c.setTelephone(request.getParameter("telephone"));
            c.setSpecialite(request.getParameter("specialite"));

            coachservices.ajouter(c);
            session.setAttribute("succes", "Coach ajouté avec succès !");
            response.sendRedirect(request.getContextPath() + "/admin/coachs");

        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("nom", request.getParameter("nom"));
            request.setAttribute("prenom", request.getParameter("prenom"));
            request.setAttribute("telephone", request.getParameter("telephone"));
            request.setAttribute("specialite", request.getParameter("specialite"));
            doGet(request, response);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
