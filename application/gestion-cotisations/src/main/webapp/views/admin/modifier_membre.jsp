<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Modifier Membre"/>
<%@ include file="/WEB-INF/includes/sidebar_admin.jsp" %>

<div class="main-content">

    <div class="page-header-actions">
        <div class="page-header">
            <h2>Modifier Membre</h2>
            <p>Modifier les informations du membre</p>
        </div>
        <a href="${pageContext.request.contextPath}/admin/membres"
           class="btn btn-secondary">
            <i class="bi bi-arrow-left"></i> Retour
        </a>
    </div>

    <c:if test="${not empty erreur}">
        <div class="alert alert-danger">
            <i class="bi bi-exclamation-circle"></i> ${erreur}
        </div>
    </c:if>

    <div class="card">
        <div class="card-header">
            <h5>Informations de ${membre.nomComplet}</h5>
            <span class="badge badge-secondary">${membre.numero}</span>
        </div>
        <div class="card-body">
            <form method="post" action="${pageContext.request.contextPath}/admin/membres">
                <input type="hidden" name="action" value="modifier"/>
                <input type="hidden" name="id" value="${membre.id}"/>
                <div class="form-row">
                    <div class="form-group">
                        <label class="form-label">Prénom *</label>
                        <input type="text" name="prenom" class="form-control"
                               value="${membre.prenom}" required/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Nom *</label>
                        <input type="text" name="nom" class="form-control"
                               value="${membre.nom}" required/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Email *</label>
                        <input type="email" name="email" class="form-control"
                               value="${membre.email}" required/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Date de naissance</label>
                        <input type="date" name="dateNaissance" class="form-control"
                               value="${membre.dateNaissance}"/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Numéro</label>
                        <input type="text" class="form-control"
                               value="${membre.numero}" disabled/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Statut</label>
                        <input type="text" class="form-control"
                               value="${membre.statut}" disabled/>
                    </div>
                </div>
                <div style="margin-top:8px;display:flex;gap:10px;">
                    <button type="submit" class="btn btn-primary">
                        <i class="bi bi-check-circle"></i> Enregistrer
                    </button>
                    <a href="${pageContext.request.contextPath}/admin/membres"
                       class="btn btn-secondary">
                        <i class="bi bi-x-circle"></i> Annuler
                    </a>
                </div>
            </form>
        </div>
    </div>

</div>

<%@ include file="/WEB-INF/includes/footer2.jsp" %>