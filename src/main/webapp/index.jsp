<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>LogMaster</title>

    <!-- Font Awesome -->
    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

    <!-- CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<!-- LOGO -->
<div class="logo-container">
    <img src="${pageContext.request.contextPath}/images/logmaster-logo.png"
         alt="LogMaster Logo">
</div>

<!-- MAIN -->
<div class="home-container">

    <a href="${pageContext.request.contextPath}/dashboard" class="nav-card">
        <i class="fa-solid fa-chart-line icon dashboard"></i>
        <span>Dashboard</span>
    </a>

    <a href="${pageContext.request.contextPath}/orders" class="nav-card">
        <i class="fa-solid fa-cart-shopping icon orders"></i>
        <span>Commandes</span>
    </a>

    <a href="${pageContext.request.contextPath}/logs" class="nav-card">
        <i class="fa-solid fa-file-lines icon logs"></i>
        <span>Logs</span>
    </a>

</div>

</body>
</html>
