<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Détail commande</title>

    <style>
        body {
            margin: 0;
            font-family: 'Segoe UI', Tahoma, sans-serif;
            background: linear-gradient(135deg, #0f2027, #203a43, #2c5364);
            color: #fff;
            min-height: 100vh;
            padding: 40px;
        }

        .container {
            max-width: 900px;
            margin: auto;
            background: rgba(255,255,255,0.08);
            border-radius: 16px;
            padding: 30px;
            backdrop-filter: blur(10px);
            box-shadow: 0 0 25px rgba(0,0,0,0.3);
        }

        h1 {
            margin-bottom: 10px;
            font-size: 28px;
        }

        .meta {
            margin-bottom: 25px;
            font-size: 15px;
            color: #d1e8ff;
        }

        .meta p {
            margin: 6px 0;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        table thead {
            background: rgba(255,255,255,0.15);
        }

        table th, table td {
            padding: 12px;
            text-align: left;
        }

        table tr {
            border-bottom: 1px solid rgba(255,255,255,0.15);
        }

        table tbody tr:hover {
            background: rgba(255,255,255,0.08);
        }

        th {
            color: #00c6ff;
            font-weight: 600;
        }

        .back {
            display: inline-block;
            margin-top: 25px;
            padding: 10px 18px;
            background: linear-gradient(135deg, #00c6ff, #0072ff);
            color: #fff;
            text-decoration: none;
            border-radius: 8px;
            font-weight: 500;
            transition: transform 0.2s, box-shadow 0.2s;
        }

        .back:hover {
            transform: translateY(-2px);
            box-shadow: 0 8px 20px rgba(0, 114, 255, 0.4);
        }
    </style>
</head>

<body>

<div class="container">

    <h1>🧾 Commande #${order.id}</h1>

    <div class="meta">
        <p><strong>Client :</strong> ${order.user.email}</p>
        <p><strong>Statut :</strong> ${order.status}</p>
        <p><strong>Date :</strong> ${order.createdAt}</p>
    </div>

    <h3>📦 Produits commandés</h3>

    <table>
        <thead>
        <tr>
            <th>Produit</th>
            <th>Prix</th>
            <th>Quantité</th>
        </tr>
        </thead>

        <tbody>
        <c:forEach var="i" items="${order.items}">
            <tr>
                <td>${i.product.name}</td>
                <td>${i.product.price}</td>
                <td>${i.quantity}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <a class="back" href="${pageContext.request.contextPath}/orders">
        ⬅ Retour aux commandes
    </a>

</div>

</body>
</html>
