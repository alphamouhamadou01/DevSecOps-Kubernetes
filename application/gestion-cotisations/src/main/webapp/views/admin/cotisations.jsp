<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Gestion des Cotisations"/>
<%@ include file="/WEB-INF/includes/sidebar_admin.jsp" %>

<div class="main-content">

    <div class="page-header-actions">
        <div class="page-header">
            <h2>Cotisations</h2>
            <p>Gérez les cotisations des membres</p>
        </div>
        <div style="display:flex;gap:8px;">
            <a href="${pageContext.request.contextPath}/admin/cotisations?action=retard"
               class="btn btn-danger">
                <i class="bi bi-clock-history"></i> Retards
            </a>
            <a href="${pageContext.request.contextPath}/admin/cotisations?action=nouvelle"
               class="btn btn-primary">
                <i class="bi bi-plus-circle"></i> Nouvelle Cotisation
            </a>
        </div>
    </div>

    <!-- Messages -->
    <c:if test="${not empty succes}">
        <div class="alert alert-success">
            <i class="bi bi-check-circle"></i> ${succes}
        </div>
        <c:remove var="succes" scope="session"/>
    </c:if>
    <c:if test="${not empty erreur}">
        <div class="alert alert-danger">
            <i class="bi bi-exclamation-circle"></i> ${erreur}
        </div>
        <c:remove var="erreur" scope="session"/>
    </c:if>

    <!-- Filtre -->
    <div class="card">
        <div class="card-body">
            <form method="get" action="${pageContext.request.contextPath}/admin/cotisations"
                  style="display:flex;gap:10px;align-items:center;">
                <label style="font-size:13px;font-weight:600;color:#555;white-space:nowrap;">
                    Filtrer par année :
                </label>
                <input type="number" name="annee" class="form-control"
                       placeholder="2026" value="${annee}"
                       style="max-width:120px;"/>
                <button type="submit" class="btn btn-primary">
                    <i class="bi bi-funnel"></i> Filtrer
                </button>
                <a href="${pageContext.request.contextPath}/admin/cotisations"
                   class="btn btn-secondary">
                    <i class="bi bi-x"></i> Tout voir
                </a>
            </form>
        </div>
    </div>

    <!-- Tableau -->
    <div class="card">
        <div class="card-header">
            <h5>Liste des Cotisations (${cotisations.size()})</h5>
        </div>
        <div class="card-body-p0">
            <table class="table">
                <thead>
                    <tr>
                        <th>Membre</th>
                        <th>Période</th>
                        <th>Montant</th>
                        <th>Mode Paiement</th>
                        <th>Date Paiement</th>
                        <th>Statut</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="cotisation" items="${cotisations}">
                        <tr>
                            <td style="font-weight:500;">${cotisation.membre.nomComplet}</td>
                            <td>${cotisation.mois}/${cotisation.annee}</td>
                            <td>
                                <fmt:formatNumber value="${cotisation.montant}"
                                    pattern="#,##0"/> FCFA
                            </td>
                            <td style="color:#666;">
                                ${cotisation.modePaiement != null ? cotisation.modePaiement : '-'}
                            </td>
                            <td style="color:#666;">
                                ${cotisation.datePaiement != null ? cotisation.datePaiement : '-'}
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
                            <td>
                                <div style="display:flex;gap:6px;">
                                    <c:if test="${cotisation.statut == 'PAYE'}">
                                        <a href="${pageContext.request.contextPath}/admin/pdf?type=recu&id=${cotisation.id}"
                                           class="btn btn-secondary btn-sm btn-icon"
                                           title="Télécharger Reçu PDF">
                                            <i class="bi bi-file-pdf"></i>
                                        </a>
                                    </c:if>
                                    <c:if test="${cotisation.statut != 'PAYE'}">
                                        <form method="post"
                                              action="${pageContext.request.contextPath}/admin/cotisations"
                                              style="display:inline">
                                            <input type="hidden" name="action" value="marquerRetard"/>
                                            <input type="hidden" name="id" value="${cotisation.id}"/>
                                            <button type="submit" class="btn btn-danger btn-sm btn-icon"
                                                    title="Marquer en retard">
                                                <i class="bi bi-clock-history"></i>
                                            </button>
                                        </form>
                                    </c:if>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty cotisations}">
                        <tr>
                            <td colspan="7">
                                <div class="empty-state">
                                    <p>Aucune cotisation enregistrée</p>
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