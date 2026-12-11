<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Espace Administrateur</title>
</head>
<body>
<jsp:include page="/WEB-INF/header.jsp" />

    <h1>Bienvenue dans votre espace administrateur</h1>

    <h2>Indicateurs de la salle de sport</h2>
    <table border="1" cellpadding="10">
        <tr>
            <th>Total Membres</th>
            <th>Total Coachs</th>
            <th>Séances Programmées</th>
            <th>Abonnements</th>
            <th>Revenu Total</th>
        </tr>
        <tr>
            <td><strong>${nbMembres}</strong></td>
            <td><strong>${nbCoachs}</strong></td>
            <td><strong>${nbSeances}</strong></td>
            <td><strong>${nbAbonnements}</strong></td>
            <td><strong>${totalRevenus} DH</strong></td>
        </tr>
    </table>

    <hr>

    <h2>Gestion de la salle de sport</h2>
    <ul>
        <li><a href="${pageContext.request.contextPath}/admin/membres">Gestion des membres</a></li>
        <li><a href="${pageContext.request.contextPath}/admin/coachs">Gestion des coachs</a></li>
        <li><a href="${pageContext.request.contextPath}/admin/abonnements">Gestion des abonnements</a></li>
        <li><a href="${pageContext.request.contextPath}/admin/seances">Gestion des séances</a></li>
        <li><a href="${pageContext.request.contextPath}/admin/reservations">Gestion des réservations</a></li>
        <li><a href="${pageContext.request.contextPath}/logout">Déconnexion</a></li>
    </ul>
<jsp:include page="/WEB-INF/footer.jsp" />

</body>
</html>
