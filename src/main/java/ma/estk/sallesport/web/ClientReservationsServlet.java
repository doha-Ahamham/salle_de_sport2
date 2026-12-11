package ma.estk.sallesport.web;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Collections;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.estk.sallesport.model.Compte;
import ma.estk.sallesport.model.Membres;
import ma.estk.sallesport.service.Membresservices;
import ma.estk.sallesport.service.Reservationservices;

@WebServlet("/client/reservations")
public class ClientReservationsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private Membresservices membresservices = new Membresservices();
    private Reservationservices reservationservices = new Reservationservices();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("compte") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Object roleObj = session.getAttribute("role");
        if (roleObj != null && !"CLIENT".equalsIgnoreCase(roleObj.toString())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Compte compte = (Compte) session.getAttribute("compte");

        try {
            Membres membre = membresservices.chercherParIdcompte(compte.getIdcompte());

            if (membre == null) {
                request.setAttribute("erreur", "Profil introuvable.");
                request.setAttribute("reservations", Collections.emptyList());
            } else {
                request.setAttribute("reservations",
                        reservationservices.afficherParMembres(membre.getIdmembres()));
            }

            request.getRequestDispatcher("/WEB-INF/reservations.jsp").forward(request, response);

        } catch (SQLException | IllegalArgumentException e) {
            e.printStackTrace();
            request.setAttribute("erreur", "Erreur lors du chargement des réservations : " + e.getMessage());
            request.setAttribute("reservations", Collections.emptyList());
            request.getRequestDispatcher("/WEB-INF/reservations.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("compte") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String idResStr = request.getParameter("idreservation");

        try {
            if (idResStr == null || idResStr.isBlank()) {
                throw new IllegalArgumentException("Réservation invalide.");
            }

            int idRes = Integer.parseInt(idResStr.trim());
            reservationservices.supprimer(idRes);
            session.setAttribute("succes", "Réservation annulée avec succès.");

        } catch (IllegalArgumentException e) {
            session.setAttribute("erreur", e.getMessage());
        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("erreur", "Erreur lors de l'annulation de la réservation.");
        }

        response.sendRedirect(request.getContextPath() + "/client/reservations");
    }
}