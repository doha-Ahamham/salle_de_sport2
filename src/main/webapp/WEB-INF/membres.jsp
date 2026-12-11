<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste_des_membres</title>
</head>
<body>
<jsp:include page="/WEB-INF/header.jsp" />

    <h2>Liste_des_membres</h2>

    <table border="1" cellpadding="8">
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Âge</th>
            <th>Téléphone</th>
            <th>Email</th>
            <th>Poids</th>
            <th>CNE</th>
            <th>Action</th>
        </tr>

        <%
            java.util.List liste = (java.util.List) request.getAttribute("membres");

            if (liste != null) {
                for (Object obj : liste) {
                    ma.estk.sallesport.model.Membres m =
                        (ma.estk.sallesport.model.Membres) obj;
        %>

        <tr>
            <td><%= m.getIdmembres() %></td>
            <td><%= m.getNom() %></td>
            <td><%= m.getPrenom() %></td>
            <td><%= m.getAge() %></td>
            <td><%= m.getTelephone() %></td>
            <td><%= m.getEmail() %></td>
            <td><%= m.getPoids() %></td>
            <td><%= m.getCne() %></td>
            <td>
            <form action="${pageContext.request.contextPath}/admin/membres"
                              method="post"
                              onsubmit="return confirm('Voulez-vous vraiment supprimer ce membre ?');">

        <input type="hidden" name="id" value="<%= m.getIdmembres() %>">
        <button type="submit">Supprimer</button>
    </form>
</td>
        </tr>

        <%
                }
            }
        %>
    </table>
  <jsp:include page="/WEB-INF/footer.jsp" />
   
</body>
</html>