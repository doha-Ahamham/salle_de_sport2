<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.estk.sallesport.model.Coach" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des coachs - Admin</title>
</head>
<body>
<jsp:include page="/WEB-INF/header.jsp" />
<h1>Gestion des coachs</h1>
<a href="${pageContext.request.contextPath}/admin/dashboard">Retour au tableau de bord</a>
<hr>

<% if (session.getAttribute("succes") != null) { %>
    <p style="color: green; font-weight: bold;">${sessionScope.succes}</p>
    <% session.removeAttribute("succes"); %>
<% } %>

<% if (request.getAttribute("erreur") != null) { %>
    <p style="color: red; font-weight: bold;">${erreur}</p>
<% } %>

<h2>Ajouter un coach</h2>
<form action="${pageContext.request.contextPath}/admin/coachs" method="post">
    Nom : <input type="text" name="nom" value="${nom}" required><br><br>
    Prénom : <input type="text" name="prenom" value="${prenom}" required><br><br>
    Téléphone : <input type="text" name="telephone" value="${telephone}"><br><br>
    Spécialité : <input type="text" name="specialite" value="${specialite}" placeholder="Ex: Musculation, Yoga..."><br><br>
    <button type="submit">Ajouter le coach</button>
</form>

<hr>

<h2>Liste des coachs</h2>
<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Prénom</th>
        <th>Téléphone</th>
        <th>Spécialité</th>
        <th>Actions</th>
    </tr>
    <%
    List<Coach> coachs = (List<Coach>) request.getAttribute("coachs");
    if (coachs != null) {
        for (Coach c : coachs) {
            pageContext.setAttribute("c", c);
    %>
    <tr>
        <td>${c.idcoach}</td>
        <td>${c.nom}</td>
        <td>${c.prenom}</td>
        <td>${c.telephone}</td>
        <td>${c.specialite}</td>
        <td>
            <form action="${pageContext.request.contextPath}/admin/coachs" method="post" 
                  onsubmit="return confirm('Voulez-vous vraiment supprimer ce coach ?');">
                <input type="hidden" name="action" value="supprimer">
                <input type="hidden" name="idcoach" value="${c.idcoach}">
                <button type="submit">Supprimer</button>
            </form>
        </td>
    </tr>
    <%  }
    } %>
</table>
<jsp:include page="/WEB-INF/footer.jsp" />

</body>
</html>
