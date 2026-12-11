package ma.estk.sallesport.web;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.estk.sallesport.model.Compte;
import ma.estk.sallesport.model.Membres;
import ma.estk.sallesport.service.Membresservices;

@WebServlet("/inscription")
public class Inscriptionservlet extends HttpServlet {

    private Membresservices membresservices = new Membresservices();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/inscription.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        try {
            String nom = request.getParameter("nom");
            String prenom = request.getParameter("prenom");
            int age = Integer.parseInt(request.getParameter("age"));
            String telephone = request.getParameter("telephone");
            String email = request.getParameter("email");
            double poids = Double.parseDouble(request.getParameter("poids"));
            String cne = request.getParameter("cne");
            String motdepasse = request.getParameter("motDePasse");

            Compte compte = new Compte();
            compte.setEmail(email);
            compte.setMotdepasse(motdepasse);
            compte.setRole("CLIENT");

            Membres membre = new Membres();
            membre.setNom(nom);
            membre.setPrenom(prenom);
            membre.setAge(age);
            membre.setTelephone(telephone);
            membre.setEmail(email);
            membre.setPoids(poids);
            membre.setCne(cne);

            membresservices.inscrireMembre(compte, membre);

            response.sendRedirect(request.getContextPath() + "/login");

        } catch (NumberFormatException e) {
            request.setAttribute("erreur", "Veuillez vérifier l'âge et le poids.");
            request.getRequestDispatcher("/WEB-INF/inscription.jsp").forward(request, response);
        } catch (SQLException | IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
            request.getRequestDispatcher("/WEB-INF/inscription.jsp").forward(request, response);
        }
    }
}
