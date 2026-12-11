<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Espace_Client - Salle_de_sport</title>
</head>
<body>
<jsp:include page="/WEB-INF/header.jsp" />

    <h1>Bienvenue_dans_votre_espace_client !</h1>

    <h2>Menu principal</h2>

    <ul>
        <li><a href="${pageContext.request.contextPath}/client/profil">Mon_profil</a></li>

        <li><a href="${pageContext.request.contextPath}/client/seances">Consulter les_séances</a></li>

        <li><a href="${pageContext.request.contextPath}/client/reservations">Mes_réservations</a></li>

        <li><a href="${pageContext.request.contextPath}/logout">Déconnexion</a></li>
    </ul>
<jsp:include page="/WEB-INF/footer.jsp" />

</body>
</html>