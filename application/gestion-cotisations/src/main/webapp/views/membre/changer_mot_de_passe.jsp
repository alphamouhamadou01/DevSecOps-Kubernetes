<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Changer Mot de Passe"/>
<%@ include file="/WEB-INF/includes/sidebar_membre.jsp" %>

<div class="main-content">

    <div class="page-header-actions">
        <div class="page-header">
            <h2>Changer le Mot de Passe</h2>
            <p>Modifiez votre mot de passe de connexion</p>
        </div>
        <a href="${pageContext.request.contextPath}/membre/dashboard"
           class="btn btn-secondary">
            <i class="bi bi-arrow-left"></i> Retour
        </a>
    </div>

    <c:if test="${not empty erreur}">
        <div class="alert alert-danger">
            <i class="bi bi-exclamation-circle"></i> ${erreur}
        </div>
    </c:if>

    <div style="max-width:500px;">
        <div class="card">
            <div class="card-header">
                <h5>Nouveau Mot de Passe</h5>
            </div>
            <div class="card-body">
                <form method="post"
                      action="${pageContext.request.contextPath}/membre/changer-mot-de-passe">
                    <div class="form-group">
                        <label class="form-label">Ancien Mot de Passe *</label>
                        <input type="password" name="ancienMotDePasse"
                               class="form-control"
                               placeholder="Votre mot de passe actuel" required/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Nouveau Mot de Passe *</label>
                        <input type="password" name="nouveauMotDePasse"
                               class="form-control"
                               placeholder="Minimum 6 caractères" required/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Confirmer Mot de Passe *</label>
                        <input type="password" name="confirmerMotDePasse"
                               class="form-control"
                               placeholder="Répétez le nouveau mot de passe" required/>
                    </div>
                    <div style="margin-top:8px;display:flex;gap:10px;">
                        <button type="submit" class="btn btn-primary">
                            <i class="bi bi-check-circle"></i> Changer
                        </button>
                        <a href="${pageContext.request.contextPath}/membre/dashboard"
                           class="btn btn-secondary">
                            <i class="bi bi-x-circle"></i> Annuler
                        </a>
                    </div>
                </form>
            </div>
        </div>
    </div>

</div>

<%@ include file="/WEB-INF/includes/footer2.jsp" %>