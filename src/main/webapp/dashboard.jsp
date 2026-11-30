<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Tableau de Bord Statistique - Bourses</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<%@ include file="header.jsp" %>

<div class="container-wide">
    <h2>Tableau de Bord Statistique des Bourses</h2>

    <div class="kpi-grid">
        <div class="kpi-card">
            <div class="kpi-value">${stats.totalDemandes}</div>
            <div class="kpi-label">Total des Demandes</div>
        </div>
        <div class="kpi-card">
            <div class="kpi-value">${stats.totalAccordees}</div>
            <div class="kpi-label">Bourses Accordées</div>
        </div>
        <div class="kpi-card">
            <div class="kpi-value"><fmt:formatNumber value="${stats.budgetTotal}" maxFractionDigits="2" /> TND</div>
            <div class="kpi-label">Budget Total Alloué</div>
        </div>
        <div class="kpi-card">
            <div class="kpi-value"><fmt:formatNumber value="${stats.moyenneGenerale}" maxFractionDigits="2" /> / 20</div>
            <div class="kpi-label">Moyenne Académique Générale</div>
        </div>
    </div>

    <table class="info-table">
        <thead>
            <tr>
                <th>CIN</th>
                <th>Nom &amp; Prénom</th>
                <th>Moyenne</th>
                <th>Revenu (TND)</th>
                <th>Enfants</th>
                <th>Montant (TND)</th>
                <th>Statut</th>
                <th>Date de Demande</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="d" items="${listeDemandes}">
                <tr>
                    <td>${d.cin}</td>
                    <td>${d.nom} ${d.prenom}</td>
                    <td>${d.moyenne} / 20</td>
                    <td>${d.revenuParental}</td>
                    <td>${d.pointsIndice}</td>
                    <td>${d.montantBourse}</td>
                    <td>
                        <c:choose>
                            <c:when test="${d.estEligible}">
                                <span class="badge badge-success">Accordé</span>
                            </c:when>
                            <c:otherwise>
                                <span class="badge badge-danger">Refusé</span>
                            </c:otherwise>
                        </c:choose>
                    </td>
                    <td>${d.dateDemande}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <a href="${pageContext.request.contextPath}/saisieCandidat.jsp" class="btn">Nouvelle Demande</a>
</div>

<%@ include file="footer.jsp" %>

</body>
</html>