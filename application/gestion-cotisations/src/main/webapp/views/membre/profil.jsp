<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Mon Profil"/>
<%@ include file="/WEB-INF/includes/sidebar_membre.jsp" %>

<div class="main-content">

    <div class="page-header-actions">
        <div class="page-header">
            <h2>Mon Profil</h2>
            <p>Gérez vos informations personnelles</p>
        </div>
        <a href="${pageContext.request.contextPath}/membre/dashboard"
           class="btn btn-secondary">
            <i class="bi bi-arrow-left"></i> Retour
        </a>
    </div>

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
    </c:if>

    <div style="display:grid;grid-template-columns:1fr 2fr;gap:24px;">

        <!-- Carte info -->
        <div class="card" style="height:fit-content;">
            <div class="card-body" style="text-align:center;padding:32px 20px;">
                <div style="width:80px;height:80px;border-radius:50%;background:#4f8ef7;
                            color:white;display:flex;align-items:center;justify-content:center;
                            font-size:32px;font-weight:700;margin:0 auto 16px;">
                    ${membre.prenom.substring(0,1)}${membre.nom.substring(0,1)}
                </div>
                <div style="font-size:18px;font-weight:600;color:#1e2a3a;margin-bottom:4px;">
                    ${membre.nomComplet}
                </div>
                <div style="font-size:12px;color:#888;margin-bottom:16px;">
                    ${membre.email}
                </div>
                <span class="badge badge-secondary" style="font-size:13px;padding:6px 12px;">
                    ${membre.numero}
                </span>
                <div style="margin-top:12px;">
                    <c:choose>
                        <c:when test="${membre.statut == 'ACTIF'}">
                            <span class="badge badge-success">Compte Actif</span>
                        </c:when>
                        <c:otherwise>
                            <span class="badge badge-danger">Compte Inactif</span>
                        </c:otherwise>
                    </c:choose>
                </div>
                <div style="margin-top:16px;padding-top:16px;border-top:1px solid #e8ecf0;
                            font-size:12px;color:#888;">
                    <div>Membre depuis</div>
                    <div style="font-weight:600;color:#444;">${membre.dateAdhesion}</div>
                </div>
            </div>
        </div>

        <!-- Formulaire modification -->
        <div class="card">
            <div class="card-header">
                <h5>Modifier mes informations</h5>
            </div>
            <div class="card-body">
                <form method="post"
                      action="${pageContext.request.contextPath}/membre/profil">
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
                            <label class="form-label">Numéro Membre</label>
                            <input type="text" class="form-control"
                                   value="${membre.numero}" disabled/>
                        </div>
                        <div class="form-group">
                            <label class="form-label">Rôle</label>
                            <input type="text" class="form-control"
                                   value="${membre.role}" disabled/>
                        </div>
                    </div>
                    <div style="margin-top:8px;display:flex;gap:10px;">
                        <button type="submit" class="btn btn-primary">
                            <i class="bi bi-check-circle"></i> Enregistrer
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