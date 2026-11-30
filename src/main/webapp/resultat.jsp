<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Confirmation et Décision de Bourse</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<%@ include file="header.jsp" %>

<div class="container">
    <h2>Demande Enregistrée avec Succès</h2>

    <table class="info-table">
        <tr>
            <th>CIN</th>
            <td>${candidatBean.cin}</td>
        </tr>
        <tr>
            <th>Nom et Prénom</th>
            <td>${candidatBean.nom} ${candidatBean.prenom}</td>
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
            <th>Statut d'Éligibilité</th>
            <td>
                <c:choose>
                    <c:when test="${candidatBean.estEligible}">
                        <span class="badge badge-success">Accordé</span>
                    </c:when>
                    <c:otherwise>
                        <span class="badge badge-danger">Refusé</span>
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
        <tr>
            <th>Décision</th>
            <td><strong>${candidatBean.decisionBourse}</strong></td>
        </tr>
        <tr>
            <th>Montant Alloué</th>
            <td><strong>${candidatBean.montantBourse} TND</strong></td>
        </tr>
    </table>

    <a href="${pageContext.request.contextPath}/dashboard" class="btn">Consulter le Tableau de Bord</a>
    <a href="${pageContext.request.contextPath}/saisieCandidat.jsp" class="btn btn-secondary">Nouvelle Demande</a>
</div>

<%@ include file="footer.jsp" %>

</body>
</html>