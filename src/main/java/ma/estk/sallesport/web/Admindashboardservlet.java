package ma.estk.sallesport.web;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.estk.sallesport.model.Abonnement;
import ma.estk.sallesport.service.Abonnementservices;
import ma.estk.sallesport.service.Coachservices;
import ma.estk.sallesport.service.Membresservices;
import ma.estk.sallesport.service.Seanceservices;

@WebServlet("/admin/dashboard")
public class Admindashboardservlet extends HttpServlet {

    private Membresservices membresservices = new Membresservices();
    private Coachservices coachservices = new Coachservices();
    private Seanceservices seanceservices = new Seanceservices();
    private Abonnementservices abonnementservices = new Abonnementservices();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("compte") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        if (!"ADMIN".equalsIgnoreCase((String) session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            List<Abonnement> abonnements = abonnementservices.afficherTous();
            double totalRevenus = 0;
            for (Abonnement a : abonnements) {
                totalRevenus += a.getPrix();
            }

            request.setAttribute("nbMembres", membresservices.afficherTous().size());
            request.setAttribute("nbCoachs", coachservices.afficherTous().size());
            request.setAttribute("nbSeances", seanceservices.afficherToutes().size());
            request.setAttribute("nbAbonnements", abonnements.size());
            request.setAttribute("totalRevenus", totalRevenus);

            request.getRequestDispatcher("/WEB-INF/dashboard-admin.jsp")
                   .forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Erreur chargement tableau de bord", e);
        }
    }
}
