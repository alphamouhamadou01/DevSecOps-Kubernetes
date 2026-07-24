<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Mes Amendes"/>
<%@ include file="/WEB-INF/includes/sidebar_membre.jsp" %>

<div class="main-content">

    <div class="page-header">
        <h2>Mes Amendes</h2>
        <p>Liste de toutes vos amendes</p>
    </div>

    <c:if test="${not empty succes}">
        <div class="alert alert-success">
            <i class="bi bi-check-circle"></i> ${succes}
        </div>
        <c:remove var="succes" scope="session"/>
    </c:if>

    <div class="card">
        <div class="card-header">
            <h5>Mes Amendes (${amendes.size()})</h5>
        </div>
        <div class="card-body-p0">
            <table class="table">
                <thead>
                    <tr>
                        <th>Montant</th>
                        <th>Date Génération</th>
                        <th>Statut</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="amende" items="${amendes}">
                        <tr>
                            <td style="font-weight:500;">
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
                            <td>
                                <c:if test="${amende.statutPaiement != 'PAYE'}">
                                    <form method="post"
                                          action="${pageContext.request.contextPath}/membre/amendes"
                                          style="display:inline">
                                        <input type="hidden" name="action" value="payer"/>
                                        <input type="hidden" name="id" value="${amende.id}"/>
                                        <button type="submit" class="btn btn-success btn-sm">
                                            <i class="bi bi-check-circle"></i> Payer
                                        </button>
                                    </form>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty amendes}">
                        <tr>
                            <td colspan="4">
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

<%@ include file="/WEB-INF/includes/footer2.jsp" %>