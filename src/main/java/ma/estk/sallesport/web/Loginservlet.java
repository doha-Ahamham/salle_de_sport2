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
import ma.estk.sallesport.service.Compteservices;

@WebServlet("/login")
public class Loginservlet extends HttpServlet {

    private Compteservices compteservices = new Compteservices();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");

        try {

            Compte compte = compteservices.connecter(email, motDePasse);

            if (compte != null) {

                HttpSession session = request.getSession();
                session.setAttribute("compte", compte);
                session.setAttribute("role", compte.getRole());

                if ("ADMIN".equalsIgnoreCase(compte.getRole())) {
                    response.sendRedirect(
                        request.getContextPath() + "/admin/dashboard");
                } else {
                    response.sendRedirect(
                        request.getContextPath() + "/client/dashboard");
                }

            } else {

                request.setAttribute("erreur",
                    "Email ou mot de passe incorrect.");

                request.getRequestDispatcher("/WEB-INF/login.jsp")
                       .forward(request, response);
            }

        } catch (SQLException | IllegalArgumentException e) {

            throw new ServletException("Erreur lors de la connexion.", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/login.jsp")
               .forward(request, response);
    }
}