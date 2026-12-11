package ma.estk.sallesport.web;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.estk.sallesport.service.Membresservices;

@WebServlet("/admin/membres")
public class Membresservlet extends HttpServlet {

    private Membresservices membresService = new Membresservices();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"ADMIN".equalsIgnoreCase(
                (String) session.getAttribute("role"))) {

            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            request.setAttribute(
                "membres", membresService.afficherTous());

            request.getRequestDispatcher(
                "/WEB-INF/membres.jsp")
                .forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(
                "Erreur lors de l'affichage des membres.", e);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        try {
            membresService.supprimer(id);
            response.sendRedirect(request.getContextPath() + "/admin/membres");

        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
    
    
    
    
    
    
    
}