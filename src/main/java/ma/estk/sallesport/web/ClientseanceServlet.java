package ma.estk.sallesport.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import ma.estk.sallesport.model.Compte;
import ma.estk.sallesport.model.Membres;
import ma.estk.sallesport.model.Reservation;
import ma.estk.sallesport.model.Seance;
import ma.estk.sallesport.service.Membresservices;
import ma.estk.sallesport.service.Reservationservices;
import ma.estk.sallesport.service.Seanceservices;

@WebServlet("/client/seances")
public class ClientseanceServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private Seanceservices seanceService = new Seanceservices();
    private Membresservices membresservices = new Membresservices();
    private Reservationservices reservationservices = new Reservationservices();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("compte") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            List<Seance> seances = seanceService.afficherToutes();
            request.setAttribute("seances", seances);
            request.getRequestDispatcher("/WEB-INF/seance.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Erreur lors du chargement des séances", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("compte") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        Compte compte = (Compte) session.getAttribute("compte");
        String idSeanceStr = request.getParameter("idseance");

        try {
            if (idSeanceStr == null || idSeanceStr.isBlank()) {
                throw new IllegalArgumentException("Séance invalide.");
            }

            int idSeance = Integer.parseInt(idSeanceStr.trim());
            Membres membre = membresservices.chercherParIdcompte(compte.getIdcompte());

            if (membre == null) {
                session.setAttribute("erreur", "Profil membre introuvable.");
                response.sendRedirect(request.getContextPath() + "/client/seances");
                return;
            }

            Reservation r = new Reservation();
            r.setIdmembres(membre.getIdmembres());
            r.setIdseance(idSeance);
            r.setAveccoach(false);

            reservationservices.ajouter(r);
            session.setAttribute("succes", "Séance réservée avec succès !");
            response.sendRedirect(request.getContextPath() + "/client/reservations");

        } catch (IllegalArgumentException e) {
            session.setAttribute("erreur", e.getMessage());
            response.sendRedirect(request.getContextPath() + "/client/seances");
        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("erreur", "Erreur SQL : " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/client/seances");
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("erreur", "Erreur : " + e.getMessage());
            response.sendRedirect(request.getContextPath() + "/client/seances");
        }
    }
}