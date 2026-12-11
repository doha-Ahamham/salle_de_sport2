<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="ma.estk.sallesport.model.Membres" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Mon Profil - Salle de Sport</title>
</head>
<body>
<jsp:include page="/WEB-INF/header.jsp" />

<% if (request.getAttribute("erreur") != null) { %>
    <div style="background-color: #ffeaa7; color: #d63031; border-left: 4px solid #d63031; padding: 10px 15px; max-width: 480px; margin: 20px auto; border-radius: 4px; font-weight: 600;">
        ${erreur}
    </div>
<% } %>

<%
Membres m = (Membres) request.getAttribute("membre");
if (m != null) {
    pageContext.setAttribute("m", m);
%>
    <div style="background: #ffffff; width: 90%; max-width: 480px; margin: 25px auto; padding: 30px 35px; border-radius: 12px; box-shadow: 0 5px 20px rgba(0,0,0,0.08); border: 1px solid #e1e8ed;">
        <h1 style="text-align: center; color: #2f3640; border-bottom: 3px solid #0097e6; padding-bottom: 12px; margin-bottom: 25px; font-size: 24px;">
            Mon Profil
        </h1>

        <form>
            <label style="display: block; font-weight: 600; color: #353b48; margin-bottom: 5px;">Nom :</label>
            <input type="text" value="${m.nom}" readonly style="width: 100%; max-width: 100%; padding: 11px; margin-bottom: 15px; border: 1px solid #dcdde1; border-radius: 6px; background-color: #f1f2f6; color: #2f3640; font-weight: 500;">

            <label style="display: block; font-weight: 600; color: #353b48; margin-bottom: 5px;">Prénom :</label>
            <input type="text" value="${m.prenom}" readonly style="width: 100%; max-width: 100%; padding: 11px; margin-bottom: 15px; border: 1px solid #dcdde1; border-radius: 6px; background-color: #f1f2f6; color: #2f3640; font-weight: 500;">

            <label style="display: block; font-weight: 600; color: #353b48; margin-bottom: 5px;">CNE :</label>
            <input type="text" value="${m.cne}" readonly style="width: 100%; max-width: 100%; padding: 11px; margin-bottom: 15px; border: 1px solid #dcdde1; border-radius: 6px; background-color: #f1f2f6; color: #2f3640; font-weight: 500;">

            <label style="display: block; font-weight: 600; color: #353b48; margin-bottom: 5px;">Âge :</label>
            <input type="text" value="${m.age} ans" readonly style="width: 100%; max-width: 100%; padding: 11px; margin-bottom: 15px; border: 1px solid #dcdde1; border-radius: 6px; background-color: #f1f2f6; color: #2f3640; font-weight: 500;">

            <label style="display: block; font-weight: 600; color: #353b48; margin-bottom: 5px;">Téléphone :</label>
            <input type="text" value="${m.telephone}" readonly style="width: 100%; max-width: 100%; padding: 11px; margin-bottom: 15px; border: 1px solid #dcdde1; border-radius: 6px; background-color: #f1f2f6; color: #2f3640; font-weight: 500;">

            <label style="display: block; font-weight: 600; color: #353b48; margin-bottom: 5px;">Adresse Email :</label>
            <input type="email" value="${m.email}" readonly style="width: 100%; max-width: 100%; padding: 11px; margin-bottom: 15px; border: 1px solid #dcdde1; border-radius: 6px; background-color: #f1f2f6; color: #2f3640; font-weight: 500;">

            <label style="display: block; font-weight: 600; color: #353b48; margin-bottom: 5px;">Poids :</label>
            <input type="text" value="${m.poids} kg" readonly style="width: 100%; max-width: 100%; padding: 11px; margin-bottom: 20px; border: 1px solid #dcdde1; border-radius: 6px; background-color: #f1f2f6; color: #2f3640; font-weight: 500;">
        </form>

        <div style="text-align: center; margin-top: 10px;">
            <a href="${pageContext.request.contextPath}/client/dashboard" 
               style="display: block; background-color: #2f3640; color: white; padding: 12px; border-radius: 6px; text-decoration: none; font-weight: bold;">
                Retour au tableau de bord
            </a>
        </div>
    </div>
<% } %>

<jsp:include page="/WEB-INF/footer.jsp" />

</body>
</html>
