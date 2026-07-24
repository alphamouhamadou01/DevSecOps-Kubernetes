<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Gestion des Membres"/>
<%@ include file="/WEB-INF/includes/sidebar_admin.jsp" %>

<div class="main-content">

    <div class="page-header-actions">
        <div class="page-header">
            <h2>Membres</h2>
            <p>Total : ${totalMembres} membre(s)</p>
        </div>
        <a href="${pageContext.request.contextPath}/admin/membres?action=nouveau"
           class="btn btn-primary">
            <i class="bi bi-person-plus"></i> Nouveau Membre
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

    <!-- Recherche -->
    <div class="card">
        <div class="card-body">
            <div style="display:flex;gap:10px;">
                <input type="text" id="searchInput" class="form-control"
                       placeholder="Rechercher en temps réel..."
                       onkeyup="filtrerTableau('searchInput', 'tableMembres')"
                       style="max-width:300px;"/>
                <form method="get" action="${pageContext.request.contextPath}/admin/membres"
                      style="display:flex;gap:8px;">
                    <input type="text" name="recherche" class="form-control"
                           placeholder="Recherche avancée..."
                           value="${recherche}" style="max-width:250px;"/>
                    <button type="submit" class="btn btn-primary">
                        <i class="bi bi-search"></i>
                    </button>
                    <a href="${pageContext.request.contextPath}/admin/membres"
                       class="btn btn-secondary">
                        <i class="bi bi-x"></i>
                    </a>
                </form>
            </div>
        </div>
    </div>

    <!-- Tableau -->
    <div class="card">
        <div class="card-header">
            <h5>Liste des Membres — Page ${pageActuelle} / ${totalPages}</h5>
        </div>
        <div class="card-body-p0">
            <table class="table" id="tableMembres">
                <thead>
                    <tr>
                        <th>Numéro</th>
                        <th>Nom Complet</th>
                        <th>Email</th>
                        <th>Date Adhésion</th>
                        <th>Rôle</th>
                        <th>Statut</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="membre" items="${membres}">
                        <tr>
                            <td><span class="badge badge-secondary">${membre.numero}</span></td>
                            <td>
                                <div style="font-weight:500;">${membre.nomComplet}</div>
                            </td>
                            <td style="color:#666;">${membre.email}</td>
                            <td>${membre.dateAdhesion}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${membre.role == 'ADMIN'}">
                                        <span class="badge badge-info">Admin</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge badge-secondary">Membre</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${membre.statut == 'ACTIF'}">
                                        <span class="badge badge-success">Actif</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge badge-danger">Inactif</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <div style="display:flex;gap:6px;">
                                    <a href="${pageContext.request.contextPath}/admin/membres?action=modifier&id=${membre.id}"
                                       class="btn btn-warning btn-sm btn-icon" title="Modifier">
                                        <i class="bi bi-pencil"></i>
                                    </a>
                                    <a href="${pageContext.request.contextPath}/admin/membres?action=toggle&id=${membre.id}"
                                       class="btn btn-secondary btn-sm btn-icon"
                                       title="Activer/Désactiver">
                                        <i class="bi bi-toggle-on"></i>
                                    </a>
                                    <a href="${pageContext.request.contextPath}/admin/membres?action=supprimer&id=${membre.id}"
                                       class="btn btn-danger btn-sm btn-icon btn-supprimer"
                                       title="Supprimer">
                                        <i class="bi bi-trash"></i>
                                    </a>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty membres}">
                        <tr>
                            <td colspan="7">
                                <div class="empty-state">
                                    <p>Aucun membre trouvé</p>
                                </div>
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>

        <!-- Pagination -->
        <c:if test="${totalPages > 1}">
            <div style="padding:16px;display:flex;justify-content:center;
                        align-items:center;gap:8px;border-top:1px solid #e8ecf0;">

                <!-- Précédent -->
                <c:choose>
                    <c:when test="${pageActuelle > 1}">
                        <a href="${pageContext.request.contextPath}/admin/membres?page=${pageActuelle - 1}<c:if test="${not empty recherche}">&recherche=${recherche}</c:if>"
                           class="btn btn-secondary btn-sm">
                            <i class="bi bi-chevron-left"></i>
                        </a>
                    </c:when>
                    <c:otherwise>
                        <button class="btn btn-secondary btn-sm" disabled>
                            <i class="bi bi-chevron-left"></i>
                        </button>
                    </c:otherwise>
                </c:choose>

                <!-- Numéros de pages -->
                <c:forEach begin="1" end="${totalPages}" var="i">
                    <c:choose>
                        <c:when test="${i == pageActuelle}">
                            <button class="btn btn-primary btn-sm"
                                    style="min-width:36px;">${i}</button>
                        </c:when>
                        <c:otherwise>
                            <a href="${pageContext.request.contextPath}/admin/membres?page=${i}<c:if test="${not empty recherche}">&recherche=${recherche}</c:if>"
                               class="btn btn-secondary btn-sm"
                               style="min-width:36px;">${i}</a>
                        </c:otherwise>
                    </c:choose>
                </c:forEach>

                <!-- Suivant -->
                <c:choose>
                    <c:when test="${pageActuelle < totalPages}">
                        <a href="${pageContext.request.contextPath}/admin/membres?page=${pageActuelle + 1}<c:if test="${not empty recherche}">&recherche=${recherche}</c:if>"
                           class="btn btn-secondary btn-sm">
                            <i class="bi bi-chevron-right"></i>
                        </a>
                    </c:when>
                    <c:otherwise>
                        <button class="btn btn-secondary btn-sm" disabled>
                            <i class="bi bi-chevron-right"></i>
                        </button>
                    </c:otherwise>
                </c:choose>

            </div>
        </c:if>

    </div>

</div>

<%@ include file="/WEB-INF/includes/footer2.jsp" %><%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Gestion des Membres"/>
<%@ include file="/WEB-INF/includes/sidebar_admin.jsp" %>

<div class="main-content">

    <div class="page-header-actions">
        <div class="page-header">
            <h2>Membres</h2>
            <p>Total : ${totalMembres} membre(s)</p>
        </div>
        <a href="${pageContext.request.contextPath}/admin/membres?action=nouveau"
           class="btn btn-primary">
            <i class="bi bi-person-plus"></i> Nouveau Membre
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

    <!-- Recherche -->
    <div class="card">
        <div class="card-body">
            <div style="display:flex;gap:10px;">
                <input type="text" id="searchInput" class="form-control"
                       placeholder="Rechercher en temps réel..."
                       onkeyup="filtrerTableau('searchInput', 'tableMembres')"
                       style="max-width:300px;"/>
                <form method="get" action="${pageContext.request.contextPath}/admin/membres"
                      style="display:flex;gap:8px;">
                    <input type="text" name="recherche" class="form-control"
                           placeholder="Recherche avancée..."
                           value="${recherche}" style="max-width:250px;"/>
                    <button type="submit" class="btn btn-primary">
                        <i class="bi bi-search"></i>
                    </button>
                    <a href="${pageContext.request.contextPath}/admin/membres"
                       class="btn btn-secondary">
                        <i class="bi bi-x"></i>
                    </a>
                </form>
            </div>
        </div>
    </div>

    <!-- Tableau -->
    <div class="card">
        <div class="card-header">
            <h5>Liste des Membres — Page ${pageActuelle} / ${totalPages}</h5>
        </div>
        <div class="card-body-p0">
            <table class="table" id="tableMembres">
                <thead>
                    <tr>
                        <th>Numéro</th>
                        <th>Nom Complet</th>
                        <th>Email</th>
                        <th>Date Adhésion</th>
                        <th>Rôle</th>
                        <th>Statut</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="membre" items="${membres}">
                        <tr>
                            <td><span class="badge badge-secondary">${membre.numero}</span></td>
                            <td>
                                <div style="font-weight:500;">${membre.nomComplet}</div>
                            </td>
                            <td style="color:#666;">${membre.email}</td>
                            <td>${membre.dateAdhesion}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${membre.role == 'ADMIN'}">
                                        <span class="badge badge-info">Admin</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge badge-secondary">Membre</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${membre.statut == 'ACTIF'}">
                                        <span class="badge badge-success">Actif</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge badge-danger">Inactif</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <div style="display:flex;gap:6px;">
                                    <a href="${pageContext.request.contextPath}/admin/membres?action=modifier&id=${membre.id}"
                                       class="btn btn-warning btn-sm btn-icon" title="Modifier">
                                        <i class="bi bi-pencil"></i>
                                    </a>
                                    <a href="${pageContext.request.contextPath}/admin/membres?action=toggle&id=${membre.id}"
                                       class="btn btn-secondary btn-sm btn-icon"
                                       title="Activer/Désactiver">
                                        <i class="bi bi-toggle-on"></i>
                                    </a>
                                    <a href="${pageContext.request.contextPath}/admin/membres?action=supprimer&id=${membre.id}"
                                       class="btn btn-danger btn-sm btn-icon btn-supprimer"
                                       title="Supprimer">
                                        <i class="bi bi-trash"></i>
                                    </a>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty membres}">
                        <tr>
                            <td colspan="7">
                                <div class="empty-state">
                                    <p>Aucun membre trouvé</p>
                                </div>
                            </td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>

        <!-- Pagination -->
        <c:if test="${totalPages > 1}">
            <div style="padding:16px;display:flex;justify-content:center;
                        align-items:center;gap:8px;border-top:1px solid #e8ecf0;">

                <!-- Précédent -->
                <c:choose>
                    <c:when test="${pageActuelle > 1}">
                        <a href="${pageContext.request.contextPath}/admin/membres?page=${pageActuelle - 1}<c:if test="${not empty recherche}">&recherche=${recherche}</c:if>"
                           class="btn btn-secondary btn-sm">
                            <i class="bi bi-chevron-left"></i>
                        </a>
                    </c:when>
                    <c:otherwise>
                        <button class="btn btn-secondary btn-sm" disabled>
                            <i class="bi bi-chevron-left"></i>
                        </button>
                    </c:otherwise>
                </c:choose>

                <!-- Numéros de pages -->
                <c:forEach begin="1" end="${totalPages}" var="i">
                    <c:choose>
                        <c:when test="${i == pageActuelle}">
                            <button class="btn btn-primary btn-sm"
                                    style="min-width:36px;">${i}</button>
                        </c:when>
                        <c:otherwise>
                            <a href="${pageContext.request.contextPath}/admin/membres?page=${i}<c:if test="${not empty recherche}">&recherche=${recherche}</c:if>"
                               class="btn btn-secondary btn-sm"
                               style="min-width:36px;">${i}</a>
                        </c:otherwise>
                    </c:choose>
                </c:forEach>

                <!-- Suivant -->
                <c:choose>
                    <c:when test="${pageActuelle < totalPages}">
                        <a href="${pageContext.request.contextPath}/admin/membres?page=${pageActuelle + 1}<c:if test="${not empty recherche}">&recherche=${recherche}</c:if>"
                           class="btn btn-secondary btn-sm">
                            <i class="bi bi-chevron-right"></i>
                        </a>
                    </c:when>
                    <c:otherwise>
                        <button class="btn btn-secondary btn-sm" disabled>
                            <i class="bi bi-chevron-right"></i>
                        </button>
                    </c:otherwise>
                </c:choose>

            </div>
        </c:if>

    </div>

</div>

<%@ include file="/WEB-INF/includes/footer2.jsp" %>