<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Erreur</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<h1>❌ Une erreur est survenue</h1>

<p>${error}</p>

<a href="${pageContext.request.contextPath}/index.jsp">Retour</a>

</body>
</html>
