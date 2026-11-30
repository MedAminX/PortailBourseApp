<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Portail Bourse - Saisie Candidat</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<%@ include file="header.jsp" %>

<div class="container">
    <h2>Formulaire de Demande de Bourse</h2>

    <div class="error-box">${erreur}</div>

    <form action="${pageContext.request.contextPath}/soumettreBourse" method="post">
        <div class="form-group">
            <label for="cin">CIN :</label>
            <input type="text" id="cin" name="cin">
        </div>

        <div class="form-group">
            <label for="nom">Nom :</label>
            <input type="text" id="nom" name="nom">
        </div>

        <div class="form-group">
            <label for="prenom">Prénom :</label>
            <input type="text" id="prenom" name="prenom">
        </div>

        <div class="form-group">
            <label for="moyenne">Moyenne Générale (/20) :</label>
            <input type="text" id="moyenne" name="moyenne">
        </div>

        <div class="form-group">
            <label for="revenuParental">Revenu Parental Annuel (TND) :</label>
            <input type="text" id="revenuParental" name="revenuParental">
        </div>

        <div class="form-group">
            <label for="pointsIndice">Points Indice (Enfants à charge) :</label>
            <input type="text" id="pointsIndice" name="pointsIndice">
        </div>

        <button type="submit">Enregistrer et Évaluer ma demande</button>
    </form>
</div>

<%@ include file="footer.jsp" %>

</body>
</html>