<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.estk.sallesport.model.Reservation" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Mes réservations</title>
</head>
<body>
<jsp:include page="/WEB-INF/header.jsp" />

    <h1>Mes réservations</h1>

    <% if (session.getAttribute("succes") != null) { %>
        <p style="color: green; font-weight: bold;">${sessionScope.succes}</p>
        <% session.removeAttribute("succes"); %>
    <% } %>

    <% if (session.getAttribute("erreur") != null) { %>
        <p style="color: red; font-weight: bold;">${sessionScope.erreur}</p>
        <% session.removeAttribute("erreur"); %>
    <% } %>

    <%
        List<Reservation> reservations =
            (List<Reservation>) request.getAttribute("reservations");
    %>

    <% if (request.getAttribute("erreur") != null) { %>
        <p style="color: red;">
            <%= request.getAttribute("erreur") %>
        </p>
    <% } %>

    <% if (reservations == null || reservations.isEmpty()) { %>

        <p>Vous n'avez aucune réservation pour le moment.</p>

    <% } else { %>

        <table border="1" cellpadding="10">
            <tr>
                <th>Séance</th>
                <th>Date et heure de la séance</th>
                <th>Statut</th>
                <th>Présence</th>
                <th>Action</th>
            </tr>

            <% for (Reservation r : reservations) {
                String statutLabel = "En attente";
                if ("CONFIRMEE".equals(r.getStatut())) {
                    statutLabel = "Confirmée";
                } else if ("ANNULEE".equals(r.getStatut())) {
                    statutLabel = "Annulée";
                }

                String presenceLabel = "À venir";
                if ("PRESENT".equals(r.getPresence())) {
                    presenceLabel = "Présent";
                } else if ("ABSENT".equals(r.getPresence())) {
                    presenceLabel = "Absent";
                }

                String dateHeureSeance = "";
                if (r.getDateSeance() != null) {
                    dateHeureSeance = r.getDateSeance().toString();
                }
                if (r.getHeureDebut() != null && r.getHeureFin() != null) {
                    dateHeureSeance += " (" + r.getHeureDebut() + " - " + r.getHeureFin() + ")";
                } else if (r.getHeureDebut() != null) {
                    dateHeureSeance += " à " + r.getHeureDebut();
                }
            %>
                <tr>
                    <td><%= r.getNomSeance() != null ? r.getNomSeance() : ("Séance #" + r.getIdseance()) %></td>
                    <td><%= dateHeureSeance %></td>
                    <td><%= statutLabel %></td>
                    <td><%= presenceLabel %></td>
                    <td>
                        <form action="${pageContext.request.contextPath}/client/reservations" method="post"
                              onsubmit="return confirm('Voulez-vous vraiment annuler cette réservation ?');">
                            <input type="hidden" name="idreservation" value="<%= r.getIdreservation() %>" />
                            <button type="submit" style="background-color:#c0392b; color:white; border:none; padding:6px 12px; border-radius:4px; cursor:pointer;">
                                Annuler
                            </button>
                        </form>
                    </td>
                </tr>
            <% } %>

        </table>

    <% } %>

    <div style="text-align: center; margin-top: 25px;">
        <a href="${pageContext.request.contextPath}/client/dashboard"
           style="display: inline-block; background-color: #2f3640; color: white; padding: 10px 22px; border-radius: 6px; text-decoration: none; font-weight: 600;">
            Retour au tableau de bord
        </a>
    </div>

<jsp:include page="/WEB-INF/footer.jsp" />

</body>
</html>