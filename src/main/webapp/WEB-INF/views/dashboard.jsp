<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>LogMaster | Dashboard</title>

    <!-- Font Awesome -->
    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

    <style>
        /* =========================
           GLOBAL
        ========================= */
        body {
            margin: 0;
            font-family: "Segoe UI", sans-serif;
            min-height: 100vh;
            background: linear-gradient(135deg, #5f2cff, #2b7cff, #4fd1c5);
            color: white;
            padding: 40px;
        }

        h1, h2 {
            margin: 0 0 15px 0;
        }

        /* =========================
           HEADER
        ========================= */
        .dashboard-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 40px;
        }

        .dashboard-header h1 {
            font-size: 32px;
        }

        .back-btn {
            text-decoration: none;
            color: white;
            background: rgba(255,255,255,0.2);
            padding: 10px 18px;
            border-radius: 12px;
            backdrop-filter: blur(10px);
            transition: 0.3s;
        }

        .back-btn:hover {
            background: rgba(255,255,255,0.35);
        }

        /* =========================
           KPI GRID
        ========================= */
        .kpi-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
            gap: 25px;
            margin-bottom: 40px;
        }

        .kpi-card {
            background: rgba(255,255,255,0.18);
            backdrop-filter: blur(12px);
            border-radius: 18px;
            padding: 25px;
            text-align: center;
            box-shadow: 0 15px 40px rgba(0,0,0,0.25);
        }

        .kpi-card h3 {
            margin: 10px 0;
            font-weight: 500;
        }

        .kpi-card p {
            font-size: 32px;
            font-weight: bold;
            margin: 0;
        }

        .kpi-icon {
            font-size: 40px;
        }

        .green { color: #4ade80; }
        .orange { color: #fbbf24; }
        .red { color: #f87171; }

        /* =========================
           TABLES
        ========================= */
        .table-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(350px, 1fr));
            gap: 30px;
            margin-bottom: 40px;
        }

        .glass-box {
            background: rgba(255,255,255,0.15);
            backdrop-filter: blur(12px);
            border-radius: 18px;
            padding: 25px;
            box-shadow: 0 15px 40px rgba(0,0,0,0.25);
        }

        .glass-box.wide {
            margin-top: 30px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
        }

        th, td {
            padding: 12px;
            text-align: left;
        }

        th {
            background: rgba(255,255,255,0.25);
        }

        tr:nth-child(even) {
            background: rgba(255,255,255,0.1);
        }
    </style>
</head>

<body>

<!-- HEADER -->
<header class="dashboard-header">
    <h1>📊 Dashboard Global</h1>
    <a href="${pageContext.request.contextPath}/index.jsp" class="back-btn">
        <i class="fa-solid fa-arrow-left"></i> Accueil
    </a>
</header>

<!-- KPI -->
<section class="kpi-grid">
    <div class="kpi-card">
        <i class="fa-solid fa-clock kpi-icon orange"></i>
        <h3>En attente</h3>
        <p>${stats.pendingOrders}</p>
    </div>

    <div class="kpi-card">
        <i class="fa-solid fa-truck-fast kpi-icon green"></i>
        <h3>Livrées</h3>
        <p>${stats.deliveredOrders}</p>
    </div>

    <div class="kpi-card">
        <i class="fa-solid fa-ban kpi-icon red"></i>
        <h3>Annulées</h3>
        <p>${stats.cancelledOrders}</p>
    </div>

    <div class="kpi-card">
        <i class="fa-solid fa-bug kpi-icon red"></i>
        <h3>Erreurs</h3>
        <p>${stats.errorCount}</p>
    </div>

    <div class="kpi-card">
        <i class="fa-solid fa-triangle-exclamation kpi-icon orange"></i>
        <h3>Warnings</h3>
        <p>${stats.warningCount}</p>
    </div>
</section>

<!-- TABLES -->
<section class="table-grid">
    <div class="glass-box">
        <h2>👤 Utilisateurs actifs</h2>
        <table>
            <tr>
                <th>Email</th>
                <th>Commandes</th>
            </tr>
            <c:forEach var="u" items="${stats.topActiveUsers}">
                <tr>
                    <td>${u._id}</td>
                    <td>${u.order_count}</td>
                </tr>
            </c:forEach>
        </table>
    </div>

    <div class="glass-box">
        <h2>📈 Événements</h2>
        <table>
            <tr>
                <th>Type</th>
                <th>Nombre</th>
            </tr>
            <c:forEach var="e" items="${stats.eventStatistics}">
                <tr>
                    <td>${e._id}</td>
                    <td>${e.count}</td>
                </tr>
            </c:forEach>
        </table>
    </div>
</section>

<section class="glass-box wide">
    <h2>🚨 Erreurs par service (24h)</h2>
    <table>
        <tr>
            <th>Service</th>
            <th>Erreurs</th>
            <th>Dernière erreur</th>
        </tr>
        <c:forEach var="err" items="${stats.errorsByService}">
            <tr>
                <td>${err._id}</td>
                <td>${err.error_count}</td>
                <td>${err.last_error}</td>
            </tr>
        </c:forEach>
    </table>
</section>

</body>
</html>
