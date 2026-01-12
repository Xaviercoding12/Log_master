<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>LogMaster | Commandes</title>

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

        h1 {
            margin-bottom: 30px;
            font-size: 32px;
        }

        /* =========================
           HEADER
        ========================= */
        .page-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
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
           TABLE CONTAINER
        ========================= */
        .table-container {
            background: rgba(255,255,255,0.15);
            backdrop-filter: blur(14px);
            border-radius: 20px;
            padding: 25px;
            box-shadow: 0 15px 40px rgba(0,0,0,0.25);
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            padding: 14px;
            text-align: left;
        }

        th {
            background: rgba(255,255,255,0.25);
            font-weight: 600;
        }

        tr:nth-child(even) {
            background: rgba(255,255,255,0.1);
        }

        /* =========================
           STATUS BADGES
        ========================= */
        .status {
            padding: 6px 12px;
            border-radius: 12px;
            font-weight: 600;
            font-size: 13px;
            display: inline-block;
        }

        .PENDING {
            background: rgba(251, 191, 36, 0.25);
            color: #fbbf24;
        }

        .DELIVERED {
            background: rgba(74, 222, 128, 0.25);
            color: #4ade80;
        }

        .CANCELLED {
            background: rgba(248, 113, 113, 0.25);
            color: #f87171;
        }

        /* =========================
           ACTION BUTTON
        ========================= */
        .details-btn {
            text-decoration: none;
            color: white;
            padding: 8px 14px;
            border-radius: 10px;
            background: rgba(255,255,255,0.2);
            transition: 0.3s;
            font-size: 14px;
        }

        .details-btn:hover {
            background: rgba(255,255,255,0.35);
        }
    </style>
</head>

<body>

<!-- HEADER -->
<div class="page-header">
    <h1>📦 Liste des commandes</h1>
    <a href="${pageContext.request.contextPath}/index.jsp" class="back-btn">
        <i class="fa-solid fa-arrow-left"></i> Accueil
    </a>
</div>

<!-- TABLE -->
<div class="table-container">
    <table>
        <tr>
            <th>ID</th>
            <th>Client</th>
            <th>Statut</th>
            <th>Date</th>
            <th>Action</th>
        </tr>

        <c:forEach var="o" items="${orders}">
            <tr>
                <td>${o.id}</td>
                <td>${o.user.email}</td>
                <td>
                    <span class="status ${o.status}">
                            ${o.status}
                    </span>
                </td>
                <td>${o.createdAt}</td>
                <td>
                    <a href="orders?action=detail&id=${o.id}" class="details-btn">
                        <i class="fa-solid fa-eye"></i> Détails
                    </a>
                </td>
            </tr>
        </c:forEach>
    </table>
</div>

</body>
</html>
