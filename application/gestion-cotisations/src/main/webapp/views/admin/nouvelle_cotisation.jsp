<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Nouvelle Cotisation"/>
<%@ include file="/WEB-INF/includes/sidebar_admin.jsp" %>

<div class="main-content">

    <div class="page-header-actions">
        <div class="page-header">
            <h2>Nouvelle Cotisation</h2>
            <p>Enregistrer une nouvelle cotisation</p>
        </div>
        <a href="${pageContext.request.contextPath}/admin/cotisations"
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
            <h5>Détails de la Cotisation</h5>
        </div>
        <div class="card-body">
            <form method="post" action="${pageContext.request.contextPath}/admin/cotisations">
                <input type="hidden" name="action" value="enregistrer"/>
                <div class="form-row">
                    <div class="form-group">
                        <label class="form-label">Membre *</label>
                        <select name="membreId" class="form-select" required>
                            <option value="">-- Sélectionner un membre --</option>
                            <c:forEach var="membre" items="${membres}">
                                <option value="${membre.id}">
                                    ${membre.nomComplet} (${membre.numero})
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Mode de Paiement *</label>
                        <select name="modePaiement" class="form-select" required>
                            <option value="ESPECES">Espèces</option>
                            <option value="VIREMENT">Virement bancaire</option>
                            <option value="MOBILE">Mobile Money</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Mois *</label>
                        <select name="mois" class="form-select" required>
                            <option value="1">Janvier</option>
                            <option value="2">Février</option>
                            <option value="3">Mars</option>
                            <option value="4">Avril</option>
                            <option value="5">Mai</option>
                            <option value="6">Juin</option>
                            <option value="7">Juillet</option>
                            <option value="8">Août</option>
                            <option value="9">Septembre</option>
                            <option value="10">Octobre</option>
                            <option value="11">Novembre</option>
                            <option value="12">Décembre</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Année *</label>
                        <input type="number" name="annee" class="form-control"
                               value="2026" min="2020" max="2030" required/>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Statut *</label>
                        <select name="statut" class="form-select" required>
                            <option value="PAYE">Payé</option>
                            <option value="EN_ATTENTE">En Attente</option>
                            <option value="EN_RETARD">En Retard</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label class="form-label">Montant</label>
                        <input type="text" class="form-control"
                               value="5 000 FCFA" disabled/>
                    </div>
                </div>
                <div style="margin-top:8px;display:flex;gap:10px;">
                    <button type="submit" class="btn btn-primary">
                        <i class="bi bi-check-circle"></i> Enregistrer
                    </button>
                    <a href="${pageContext.request.contextPath}/admin/cotisations"
                       class="btn btn-secondary">
                        <i class="bi bi-x-circle"></i> Annuler
                    </a>
                </div>
            </form>
        </div>
    </div>

</div>

<%@ include file="/WEB-INF/includes/footer2.jsp" %>