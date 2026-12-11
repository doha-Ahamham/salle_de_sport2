<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.estk.sallesport.model.Seance" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Les séances</title>
</head>
<body>
<jsp:include page="/WEB-INF/header.jsp" />

<h1>Liste des séances disponibles</h1>

<% if (session.getAttribute("succes") != null) { %>
    <p style="color: green; font-weight: bold;">${sessionScope.succes}</p>
    <% session.removeAttribute("succes"); %>
<% } %>

<% if (session.getAttribute("erreur") != null) { %>
    <p style="color: red; font-weight: bold;">${sessionScope.erreur}</p>
    <% session.removeAttribute("erreur"); %>
<% } %>

<%
List<Seance> seances = (List<Seance>) request.getAttribute("seances");
if (seances == null || seances.isEmpty()) {
%>
    <p>Aucune séance disponible pour le moment.</p>
<% } else { %>

<table border="1" cellpadding="10">
    <tr>
        <th>Nom séance</th>
        <th>Description</th>
        <th>Date</th>
        <th>Heure début</th>
        <th>Heure fin</th>
        <th>Capacité</th>
        <th>Coach</th>
        <th>Action</th>
    </tr>

    <% for (Seance s : seances) { 
        pageContext.setAttribute("s", s);
    %>
    <tr>
        <td>${s.nomseance}</td>
        <td>${s.description}</td>
        <td>${s.date}</td>
        <td>${s.heuredebut}</td>
        <td>${s.heurefin}</td>
        <td>${s.capacite}</td>
        <td>${empty s.idcoach ? 'Sans coach' : s.idcoach}</td>
        <td>
            <form action="${pageContext.request.contextPath}/client/seances" method="post">
                <input type="hidden" name="idseance" value="${s.idseance}" />
                <button type="submit">Réserver</button>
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
