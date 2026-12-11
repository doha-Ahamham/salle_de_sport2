<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/style.css">


<header>
    <h2>Salle de Sport - EST Khénifra</h2>
    <nav>
        <% if ("ADMIN".equalsIgnoreCase((String) session.getAttribute("role"))) { %>
            <a href="${pageContext.request.contextPath}/admin/dashboard">Dashboard</a>
            <a href="${pageContext.request.contextPath}/admin/seances">Séances</a>
            <a href="${pageContext.request.contextPath}/admin/coachs">Coachs</a>
            <a href="${pageContext.request.contextPath}/admin/abonnements">Abonnements</a>
        <% } else if ("CLIENT".equalsIgnoreCase((String) session.getAttribute("role"))) { %>
            <a href="${pageContext.request.contextPath}/client/dashboard">Accueil</a>
            <a href="${pageContext.request.contextPath}/client/profil">Mon Profil</a>
            <a href="${pageContext.request.contextPath}/client/seances">Séances</a>
            <a href="${pageContext.request.contextPath}/client/reservations">Mes Réservations</a>
        <% } %>
        <% if (session.getAttribute("compte") != null) { %>
            <a href="${pageContext.request.contextPath}/logout" style="background-color: #e84118;">Déconnexion</a>
        <% } %>
    </nav>
</header>
<div class="container">
