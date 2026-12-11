<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Inscription - Salle de Sport</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/style.css?v=2">
</head>
<body class="auth-page">

    <div class="auth-card" style="max-width: 500px;">
        <h1>Créer un compte</h1>

        <% if (request.getAttribute("erreur") != null) { %>
            <div class="error-box">${erreur}</div>
        <% } %>

        <form action="${pageContext.request.contextPath}/inscription" method="post">
            <label>Nom :</label>
            <input type="text" name="nom" placeholder="Votre nom" required>

            <label>Prénom :</label>
            <input type="text" name="prenom" placeholder="Votre prénom" required>

            <label>Âge :</label>
            <input type="number" name="age" min="14" max="100" placeholder="Ex: 22" required>

            <label>Téléphone :</label>
            <input type="tel" name="telephone" placeholder="Ex: 0612345678" required>

            <label>Adresse Email :</label>
            <input type="email" name="email" placeholder="exemple@gmail.com" required>

            <label>Poids (kg) :</label>
            <input type="number" step="0.1" name="poids" placeholder="Ex: 70.5" required>

            <label>CNE :</label>
            <input type="text" name="cne" placeholder="Ex: M130000000" required>

            <label>Mot de passe :</label>
            <input type="password" name="motDePasse" placeholder="••••••••" required>

            <button type="submit">S'inscrire</button>
        </form>

        <div class="auth-link">
            Déjà inscrit ? 
            <a href="${pageContext.request.contextPath}/login">Se connecter</a>
        </div>
    </div>

    <jsp:include page="/WEB-INF/footer.jsp" />

</body>
</html>
