<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Gestion des Amendes"/>
<%@ include file="/WEB-INF/includes/sidebar_admin.jsp" %>

<div class="main-content">

    <div class="page-header-actions">
        <div class="page-header">
            <h2>Amendes</h2>
            <p>Gérez les amendes des membres</p>
        </div>
        <a href="${pageContext.request.contextPath}/admin/amendes?action=genererAuto"
           class="btn btn-warning">
            <i class="bi bi-lightning"></i> Générer Amendes Auto
        </a>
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

    <!-- Amendes non payées -->
    <div class="card">
        <div class="card-header">
            <h5>Amendes Non Payées (${amendesNonPayees.size()})</h5>
        </div>
        <div class="card-body-p0">
            <table class="table">
                <thead>
                    <tr>
                        <th>Membre</th>
                        <th>Montant</th>
                        <th>Date Génération</th>
                        <th>Statut</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="amende" items="${amendesNonPayees}">
                        <tr>
                            <td style="font-weight:500;">${amende.membre.nomComplet}</td>
                            <td>
                                <fmt:formatNumber value="${amende.montant}"
                                    pattern="#,##0"/> FCFA
                            </td>
                            <td style="color:#666;">${amende.dateGeneration}</td>
                            <td><span class="badge badge-danger">Non Payée</span></td>
                            <td>
                                <form method="post"
                                      action="${pageContext.request.contextPath}/admin/amendes"
                                      style="display:inline">
                                    <input type="hidden" name="action" value="payer"/>
                                    <input type="hidden" name="id" value="${amende.id}"/>
                                    <button type="submit" class="btn btn-success btn-sm">
                                        <i class="bi bi-check-circle"></i> Payer
                                    </button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty amendesNonPayees}">
                        <tr>
                            <td colspan="5">
                                <div class="empty-state">
                                    <p>Aucune amende non payée</p>
                                </div>
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Historique -->
    <div class="card">
        <div class="card-header">
            <h5>Historique des Amendes (${amendes.size()})</h5>
        </div>
        <div class="card-body-p0">
            <table class="table">
                <thead>
                    <tr>
                        <th>Membre</th>
                        <th>Montant</th>
                        <th>Date Génération</th>
                        <th>Statut</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="amende" items="${amendes}">
                        <tr>
                            <td style="font-weight:500;">${amende.membre.nomComplet}</td>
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
                            <td colspan="4">
                                <div class="empty-state">
                                    <p>Aucune amende enregistrée</p>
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