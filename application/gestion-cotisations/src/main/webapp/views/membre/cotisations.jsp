<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Mes Cotisations"/>
<%@ include file="/WEB-INF/includes/sidebar_membre.jsp" %>

<div class="main-content">

    <div class="page-header">
        <h2>Mes Cotisations</h2>
        <p>Historique de toutes vos cotisations</p>
    </div>

    <div class="card">
        <div class="card-header">
            <h5>Historique (${cotisations.size()})</h5>
        </div>
        <div class="card-body-p0">
            <table class="table">
                <thead>
                    <tr>
                        <th>Période</th>
                        <th>Montant</th>
                        <th>Mode Paiement</th>
                        <th>Date Paiement</th>
                        <th>Statut</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="cotisation" items="${cotisations}">
                        <tr>
                            <td style="font-weight:500;">${cotisation.mois}/${cotisation.annee}</td>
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
                        </tr>
                    </c:forEach>
                    <c:if test="${empty cotisations}">
                        <tr>
                            <td colspan="5">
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