<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Page introuvable (404)</title></head>
<body>


    <h1>Erreur 404 - Page introuvable</h1>
    <p>La page que vous demandez n'existe pas.</p>
    <a href="${pageContext.request.contextPath}/">Retour à l'accueil</a>
 <jsp:include page="/WEB-INF/footer.jsp" />
    
</body>
</html>
