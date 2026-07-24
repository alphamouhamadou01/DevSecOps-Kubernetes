<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Nouveau Membre"/>
<%@ include file="/WEB-INF/includes/sidebar_admin.jsp" %>

<div class="main-content">

    <div class="page-header-actions">
        <div class="page-header">
            <h2>Nouveau Membre</h2>
            <p>Ajouter un nouveau membre à l'association</p>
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
            <h5>Informations du Membre</h5>
        </div>
        <div class="card-body">
            <form method="post" action="${pageContext.request.contextPath}/admin/membres">
                <input type="hidden" name="action" value="ajouter"/>
                <div class="form-row">
                    <div class="form-group">
                        <label class="form-label">Prénom *</label>
                        <input type="text" name="prenom" class="form-control"
                               placeholder="Prénom du membre" required/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Nom *</label>
                        <input type="text" name="nom" class="form-control"
                               placeholder="Nom du membre" required/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Email *</label>
                        <input type="email" name="email" class="form-control"
                               placeholder="email@exemple.com" required/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Date de naissance</label>
                        <input type="date" name="dateNaissance" class="form-control"/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Date d'adhésion *</label>
                        <input type="date" name="dateAdhesion" class="form-control" required/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Mot de passe *</label>
                        <input type="password" name="motDePasse" class="form-control"
                               placeholder="Mot de passe" required/>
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