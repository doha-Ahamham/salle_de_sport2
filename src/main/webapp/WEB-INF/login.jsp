<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Connexion - Salle de Sport</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/style.css?v=2">
</head>
<body class="auth-page">

    <div class="auth-card">
        <h1>Connexion</h1>

        <% if (request.getAttribute("erreur") != null) { %>
            <div class="error-box">${erreur}</div>
        <% } %>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <label>Adresse Email :</label>
            <input type="email" name="email" placeholder="exemple@gmail.com" required>

            <label>Mot de passe :</label>
            <input type="password" name="motDePasse" placeholder="••••••••" required>

            <button type="submit">Se connecter</button>
        </form>

        <div class="auth-link">
            Vous n'avez pas de compte ? 
            <a href="${pageContext.request.contextPath}/inscription">Créer un compte</a>
        </div>
    </div>

    <jsp:include page="/WEB-INF/footer.jsp" />

</body>
</html>
