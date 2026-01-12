<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>LogMaster | Logs</title>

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
            background: linear-gradient(135deg, #0f2027, #203a43, #2c5364);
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
            background: rgba(255,255,255,0.12);
            backdrop-filter: blur(16px);
            border-radius: 20px;
            padding: 25px;
            box-shadow: 0 15px 40px rgba(0,0,0,0.35);
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            padding: 14px;
            text-align: left;
            font-size: 14px;
        }

        th {
            background: rgba(255,255,255,0.25);
            font-weight: 600;
        }

        tr:nth-child(even) {
            background: rgba(255,255,255,0.08);
        }

        /* =========================
           LOG LEVEL BADGES
        ========================= */
        .level {
            padding: 6px 12px;
            border-radius: 12px;
            font-weight: 700;
            font-size: 12px;
            letter-spacing: 0.5px;
            display: inline-block;
        }

        .INFO {
            background: rgba(59, 130, 246, 0.25);
            color: #60a5fa;
        }

        .WARNING {
            background: rgba(251, 191, 36, 0.25);
            color: #fbbf24;
        }

        .ERROR {
            background: rgba(248, 113, 113, 0.25);
            color: #f87171;
        }

        /* =========================
           SERVICE TAG
        ========================= */
        .service {
            background: rgba(255,255,255,0.15);
            padding: 4px 10px;
            border-radius: 10px;
            font-size: 13px;
        }

        /* =========================
           MESSAGE
        ========================= */
        .message {
            max-width: 450px;
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
        }
    </style>
</head>

<body>

<!-- HEADER -->
<div class="page-header">
    <h1>🧾 Logs applicatifs</h1>
    <a href="${pageContext.request.contextPath}/index.jsp" class="back-btn">
        <i class="fa-solid fa-arrow-left"></i> Accueil
    </a>
</div>

<!-- TABLE -->
<div class="table-container">
    <table>
        <tr>
            <th>Date</th>
            <th>Niveau</th>
            <th>Service</th>
            <th>Message</th>
        </tr>

        <c:forEach var="l" items="${logs}">
            <tr>
                <td>${l.timestamp}</td>
                <td>
                    <span class="level ${l.level}">
                            ${l.level}
                    </span>
                </td>
                <td>
                    <span class="service">
                            ${l.service}
                    </span>
                </td>
                <td class="message">${l.message}</td>
            </tr>
        </c:forEach>
    </table>
</div>

</body>
</html>
