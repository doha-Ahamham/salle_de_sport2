<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.estk.sallesport.model.Abonnement" %>
<%@ page import="ma.estk.sallesport.model.Membres" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des abonnements - Admin</title>
</head>
<body>
<jsp:include page="/WEB-INF/header.jsp" />


<h1>Gestion des abonnements</h1>
<a href="${pageContext.request.contextPath}/admin/dashboard">Retour au tableau de bord</a>
<hr>

<% if (session.getAttribute("succes") != null) { %>
    <p style="color: green; font-weight: bold;">${sessionScope.succes}</p>
    <% session.removeAttribute("succes"); %>
<% } %>

<% if (request.getAttribute("erreur") != null) { %>
    <p style="color: red; font-weight: bold;">${erreur}</p>
<% } %>

<h2>Ajouter un abonnement</h2>
<form action="${pageContext.request.contextPath}/admin/abonnements" method="post">
    Adhérent : 
    <select name="idmembres" required>
        <option value="">-- Choisir un adhérent --</option>
        <%
        List<Membres> membres = (List<Membres>) request.getAttribute("membres");
        String idmembresForm = (String) request.getAttribute("idmembresForm");
        if (membres != null) {
            for (Membres m : membres) {
                pageContext.setAttribute("m", m);
                String selected = (idmembresForm != null && idmembresForm.equals(String.valueOf(m.getIdmembres()))) ? "selected" : "";
        %>
            <option value="${m.idmembres}" <%= selected %>>${m.nom} ${m.prenom}</option>
        <%  }
        } %>
    </select><br><br>

    Type : 
    <select name="type" required>
        <option value="Mensuel" ${type == 'Mensuel' ? 'selected' : ''}>Mensuel</option>
        <option value="Trimestriel" ${type == 'Trimestriel' ? 'selected' : ''}>Trimestriel</option>
        <option value="Annuel" ${type == 'Annuel' ? 'selected' : ''}>Annuel</option>
    </select><br><br>

    Prix (DH) : <input type="number" step="0.01" name="prix" value="${prix}" required><br><br>
    Date début : <input type="date" name="datedebut" value="${datedebut}" required><br><br>
    Date fin : <input type="date" name="datefin" value="${datefin}" required><br><br>
    
    <button type="submit">Ajouter l'abonnement</button>
</form>

<hr>

<h2>Liste des abonnements</h2>
<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Type</th>
        <th>Prix</th>
        <th>Date début</th>
        <th>Date fin</th>
        <th>ID Adhérent</th>
        <th>Actions</th>
    </tr>
    <%
    List<Abonnement> abonnements = (List<Abonnement>) request.getAttribute("abonnements");
    if (abonnements != null) {
        for (Abonnement a : abonnements) {
            pageContext.setAttribute("a", a);
    %>
    <tr>
        <td>${a.idabonnement}</td>
        <td>${a.type}</td>
        <td>${a.prix} DH</td>
        <td>${a.datedebut}</td>
        <td>${a.datefin}</td>
        <td>${a.idmembres}</td>
        <td>
            <form action="${pageContext.request.contextPath}/admin/abonnements" method="post" 
                  onsubmit="return confirm('Voulez-vous vraiment supprimer cet abonnement ?');">
                <input type="hidden" name="action" value="supprimer">
                <input type="hidden" name="idabonnement" value="${a.idabonnement}">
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
