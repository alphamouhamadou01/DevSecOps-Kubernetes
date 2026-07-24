<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Mon Tableau de bord"/>
<%@ include file="/WEB-INF/includes/sidebar_membre.jsp" %>

<div class="main-content">

    <div class="page-header">
        <h2>Bonjour, ${membreNom}</h2>
        <p>Voici un résumé de votre situation</p>
    </div>

    <c:if test="${not empty succes}">
        <div class="alert alert-success">
            <i class="bi bi-check-circle"></i> ${succes}
        </div>
        <c:remove var="succes" scope="session"/>
    </c:if>

    <!-- Stats -->
    <div style="display:grid;grid-template-columns:repeat(3,1fr);gap:16px;margin-bottom:24px;">

        <div class="stat-card">
            <div class="stat-card-info">
                <h3>${totalCotisations}</h3>
                <p>Mes Cotisations</p>
            </div>
            <div class="stat-card-icon stat-icon-green">
                <i class="bi bi-cash-stack"></i>
            </div>
        </div>

        <div class="stat-card">
            <div class="stat-card-info">
                <h3>${totalAmendes}</h3>
                <p>Amendes Non Payées</p>
            </div>
            <div class="stat-card-icon stat-icon-red">
                <i class="bi bi-exclamation-circle"></i>
            </div>
        </div>

        <div class="stat-card">
            <div class="stat-card-info">
                <h3>Actif</h3>
                <p>Statut du Compte</p>
            </div>
            <div class="stat-card-icon stat-icon-blue">
                <i class="bi bi-shield-check"></i>
            </div>
        </div>

    </div>

    <!-- Tableaux -->
    <div style="display:grid;grid-template-columns:1fr 1fr;gap:24px;">

        <!-- Mes cotisations -->
        <div class="card">
            <div class="card-header">
                <h5>Mes Cotisations</h5>
                <a href="${pageContext.request.contextPath}/membre/cotisations"
                   class="btn btn-outline btn-sm">Voir tout</a>
            </div>
            <div class="card-body-p0">
                <table class="table">
                    <thead>
                        <tr>
                            <th>Période</th>
                            <th>Montant</th>
                            <th>Statut</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="cotisation" items="${cotisations}" end="4">
                            <tr>
                                <td>${cotisation.mois}/${cotisation.annee}</td>
                                <td>
                                    <fmt:formatNumber value="${cotisation.montant}"
                                        pattern="#,##0"/> FCFA
                                </td>
                                <td>
                                    <c:choose>
                                        <c:when test="${cotisation.statut == 'PAYE'}">
                                            <span class="badge badge-success">Payé</span>
                                        </c:when>
                                        <c:when test="${cotisation.statut == 'EN_RETARD'}">
                                            <span class="badge badge-danger">En retard</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge badge-warning">En attente</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty cotisations}">
                            <tr>
                                <td colspan="3">
                                    <div class="empty-state">
                                        <p>Aucune cotisation</p>
                                    </div>
                                </td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>

        <!-- Mes amendes -->
        <div class="card">
            <div class="card-header">
                <h5>Mes Amendes</h5>
                <a href="${pageContext.request.contextPath}/membre/amendes"
                   class="btn btn-outline btn-sm">Voir tout</a>
            </div>
            <div class="card-body-p0">
                <table class="table">
                    <thead>
                        <tr>
                            <th>Montant</th>
                            <th>Date</th>
                            <th>Statut</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="amende" items="${amendes}" end="4">
                            <tr>
                                <td>
                                    <fmt:formatNumber value="${amende.montant}"
                                        pattern="#,##0"/> FCFA
                                </td>
                                <td style="color:#666;">${amende.dateGeneration}</td>
                                <td>
                                    <c:choose>
                                        <c:when test="${amende.statutPaiement == 'PAYE'}">
                                            <span class="badge badge-success">Payée</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge badge-danger">Non Payée</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty amendes}">
                            <tr>
                                <td colspan="3">
                                    <div class="empty-state">
                                        <p>Aucune amende</p>
                                    </div>
                                </td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>

    </div>

</div>

<%@ include file="/WEB-INF/includes/footer2.jsp" %>