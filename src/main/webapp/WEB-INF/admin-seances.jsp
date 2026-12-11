<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.estk.sallesport.model.Seance" %>
<%@ page import="ma.estk.sallesport.model.Coach" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des séances - Admin</title>
</head>
<body>
<jsp:include page="/WEB-INF/header.jsp" />

<h1>Gestion des séances</h1>
<a href="${pageContext.request.contextPath}/admin/dashboard">Retour au tableau de bord</a>
<hr>

<% if (session.getAttribute("succes") != null) { %>
    <p style="color: green; font-weight: bold;">${sessionScope.succes}</p>
    <% session.removeAttribute("succes"); %>
<% } %>

<% if (request.getAttribute("erreur") != null) { %>
    <p style="color: red; font-weight: bold;">${erreur}</p>
<% } %>

<h2>Ajouter une séance</h2>
<form action="${pageContext.request.contextPath}/admin/seances" method="post">
    Nom séance : <input type="text" name="nomseance" value="${nomseance}" required><br><br>
    Description : <input type="text" name="description" value="${description}"><br><br>
    Date : <input type="date" name="date" value="${date}" required><br><br>
    Heure début : <input type="time" name="heuredebut" value="${heuredebut}" required><br><br>
    Heure fin : <input type="time" name="heurefin" value="${heurefin}" required><br><br>
    Capacité : <input type="number" name="capacite" min="1" value="${capacite}" required><br><br>
    Coach : 
    <select name="idcoach">
        <option value="">-- Sans coach --</option>
        <%
        List<Coach> coachs = (List<Coach>) request.getAttribute("coachs");
        String idcoachForm = (String) request.getAttribute("idcoachForm");
        if (coachs != null) {
            for (Coach c : coachs) {
                pageContext.setAttribute("c", c);
                String selected = (idcoachForm != null && idcoachForm.equals(String.valueOf(c.getIdcoach()))) ? "selected" : "";
        %>
            <option value="${c.idcoach}" <%= selected %>>${c.nom} ${c.prenom} (${c.specialite})</option>
        <%  }
        } %>
    </select><br><br>
    <button type="submit">Ajouter la séance</button>
</form>

<hr>

<h2>Rechercher / Filtrer les séances</h2>
<form action="${pageContext.request.contextPath}/admin/seances" method="get">
    Nom : <input type="text" name="motCle" value="${motCle}" placeholder="Ex: Yoga, Cardio...">
    Coach : 
    <select name="idCoach">
        <option value="">-- Tous les coachs --</option>
        <%
        Integer idCoachSel = (Integer) request.getAttribute("idCoachSelectionne");
        if (coachs != null) {
            for (Coach c : coachs) {
                pageContext.setAttribute("c", c);
                String selected = (idCoachSel != null && idCoachSel == c.getIdcoach()) ? "selected" : "";
        %>
            <option value="${c.idcoach}" <%= selected %>>${c.nom} ${c.prenom}</option>
        <%  }
        } %>
    </select>
    <button type="submit">Filtrer</button>
    <a href="${pageContext.request.contextPath}/admin/seances">Réinitialiser</a>
</form>

<br>

<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Description</th>
        <th>Date</th>
        <th>Début</th>
        <th>Fin</th>
        <th>Capacité</th>
        <th>ID Coach</th>
        <th>Actions</th>
    </tr>
    <%
    List<Seance> seances = (List<Seance>) request.getAttribute("seances");
    if (seances != null) {
        for (Seance s : seances) {
            pageContext.setAttribute("s", s);
    %>
    <tr>
        <td>${s.idseance}</td>
        <td>${s.nomseance}</td>
        <td>${s.description}</td>
        <td>${s.date}</td>
        <td>${s.heuredebut}</td>
        <td>${s.heurefin}</td>
        <td>${s.capacite}</td>
        <td>${empty s.idcoach ? 'Sans coach' : s.idcoach}</td>
        <td>
            <form action="${pageContext.request.contextPath}/admin/seances" method="post" 
                  onsubmit="return confirm('Voulez-vous vraiment supprimer cette séance ?');">
                <input type="hidden" name="action" value="supprimer">
                <input type="hidden" name="idseance" value="${s.idseance}">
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
