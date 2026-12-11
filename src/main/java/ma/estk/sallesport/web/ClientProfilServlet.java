package ma.estk.sallesport.web;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.estk.sallesport.model.Compte;
import ma.estk.sallesport.model.Membres;
import ma.estk.sallesport.service.Membresservices;

@WebServlet("/client/profil")
public class ClientProfilServlet extends HttpServlet {

    private Membresservices membresservices = new Membresservices();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("compte") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        if (!"CLIENT".equalsIgnoreCase(
                (String) session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Compte compte = (Compte) session.getAttribute("compte");

        try {
            Membres membre = membresservices
                    .chercherParIdcompte(compte.getIdcompte());

            if (membre == null) {
                request.setAttribute("erreur",
                        "Aucun profil trouvé.");
            }

            request.setAttribute("membre", membre);

            request.getRequestDispatcher("/WEB-INF/profil.jsp")
                   .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}