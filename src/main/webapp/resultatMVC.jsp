<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Bulletin de Décision - MVC</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<%@ include file="header.jsp" %>

<div class="container">
    <h2>Bulletin de Décision de Bourse (MVC)</h2>

    <table class="info-table">
        <tr>
            <th>CIN</th>
            <td>${candidatBean.cin}</td>
        </tr>
        <tr>
            <th>Nom</th>
            <td>${candidatBean.nom}</td>
        </tr>
        <tr>
            <th>Prénom</th>
            <td>${candidatBean.prenom}</td>
        </tr>
        <tr>
            <th>Moyenne Générale</th>
            <td>${candidatBean.moyenne} / 20</td>
        </tr>
        <tr>
            <th>Revenu Parental</th>
            <td>${candidatBean.revenuParental} TND</td>
        </tr>
        <tr>
            <th>Points Indice</th>
            <td>${candidatBean.pointsIndice}</td>
        </tr>
        <tr>
            <th>Décision de la Commission</th>
            <td><strong>${candidatBean.decisionBourse}</strong></td>
        </tr>
    </table>

    <a href="${pageContext.request.contextPath}/saisieCandidat.jsp" class="btn btn-secondary">Nouvelle demande</a>
</div>

<%@ include file="footer.jsp" %>

</body>
</html>