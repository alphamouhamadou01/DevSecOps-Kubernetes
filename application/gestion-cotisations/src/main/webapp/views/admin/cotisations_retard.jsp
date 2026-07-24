<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Cotisations en Retard"/>
<%@ include file="/WEB-INF/includes/sidebar_admin.jsp" %>

<div class="main-content">

    <div class="page-header-actions">
        <div class="page-header">
            <h2>Cotisations en Retard</h2>
            <p>Liste des membres en retard de paiement</p>
        </div>
        <div style="display:flex;gap:8px;">
            <a href="${pageContext.request.contextPath}/admin/amendes?action=genererAuto"
               class="btn btn-warning">
                <i class="bi bi-lightning"></i> Générer Amendes Auto
            </a>
            <a href="${pageContext.request.contextPath}/admin/cotisations"
               class="btn btn-secondary">
                <i class="bi bi-arrow-left"></i> Retour
            </a>
        </div>
    </div>

    <c:if test="${not empty succes}">
        <div class="alert alert-success">
            <i class="bi bi-check-circle"></i> ${succes}
        </div>
        <c:remove var="succes" scope="session"/>
    </c:if>

    <div class="card">
        <div class="card-header">
            <h5>Membres en Retard (${cotisations.size()})</h5>
        </div>
        <div class="card-body-p0">
            <table class="table">
                <thead>
                    <tr>
                        <th>Membre</th>
                        <th>Numéro</th>
                        <th>Période</th>
                        <th>Montant</th>
                        <th>Statut</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="cotisation" items="${cotisations}">
                        <tr>
                            <td style="font-weight:500;">${cotisation.membre.nomComplet}</td>
                            <td>
                                <span class="badge badge-secondary">
                                    ${cotisation.membre.numero}
                                </span>
                            </td>
                            <td>${cotisation.mois}/${cotisation.annee}</td>
                            <td>
                                <fmt:formatNumber value="${cotisation.montant}"
                                    pattern="#,##0"/> FCFA
                            </td>
                            <td><span class="badge badge-danger">En retard</span></td>
                            <td>
                                <a href="${pageContext.request.contextPath}/admin/amendes"
                                   class="btn btn-warning btn-sm">
                                    <i class="bi bi-exclamation-circle"></i> Voir Amendes
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty cotisations}">
                        <tr>
                            <td colspan="6">
                                <div class="empty-state">
                                    <p>Aucune cotisation en retard !</p>
                                </div>
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>

</div>

<%@ include file="/WEB-INF/includes/footer2.jsp" %>