<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<% request.setCharacterEncoding("UTF-8"); %>
<jsp:useBean id="candidat" class="tn.isg.bourse.model.CandidatBourse" scope="request" />
<jsp:setProperty name="candidat" property="*" />
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Traitement Direct - Model 1</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="container">
    <h2>Résultat de l'Évaluation (Mode Direct - Model 1)</h2>

    <table class="info-table">
        <tr>
            <th>CIN</th>
            <td><jsp:getProperty name="candidat" property="cin" /></td>
        </tr>
        <tr>
            <th>Nom</th>
            <td><jsp:getProperty name="candidat" property="nom" /></td>
        </tr>
        <tr>
            <th>Prénom</th>
            <td><jsp:getProperty name="candidat" property="prenom" /></td>
        </tr>
        <tr>
            <th>Moyenne Générale</th>
            <td><jsp:getProperty name="candidat" property="moyenne" /> / 20</td>
        </tr>
        <tr>
            <th>Revenu Parental</th>
            <td><jsp:getProperty name="candidat" property="revenuParental" /> TND</td>
        </tr>
        <tr>
            <th>Points Indice</th>
            <td><jsp:getProperty name="candidat" property="pointsIndice" /></td>
        </tr>
        <tr>
            <th>Décision de la Commission</th>
            <td><strong><jsp:getProperty name="candidat" property="decisionBourse" /></strong></td>
        </tr>
    </table>

    <a href="saisieCandidat.jsp" class="btn btn-secondary">Retour au formulaire</a>
</div>

</body>
</html>