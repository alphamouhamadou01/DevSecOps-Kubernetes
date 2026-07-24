<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle} - Gestion Cotisations</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>

<!-- SIDEBAR -->
<div class="sidebar">
    <div class="sidebar-brand">
        <h4>Gestion Cotisations</h4>
        <small>Administration</small>
    </div>
    <nav class="sidebar-nav">
        <div class="nav-section">Principal</div>
        <a href="${pageContext.request.contextPath}/admin/dashboard"
           class="${pageTitle == 'Tableau de bord Admin' ? 'active' : ''}">
            <i class="bi bi-grid-1x2"></i> Tableau de bord
        </a>

        <div class="nav-section">Gestion</div>
        <a href="${pageContext.request.contextPath}/admin/membres"
           class="${pageTitle == 'Gestion des Membres' ? 'active' : ''}">
            <i class="bi bi-people"></i> Membres
        </a>
        <a href="${pageContext.request.contextPath}/admin/cotisations"
           class="${pageTitle == 'Gestion des Cotisations' ? 'active' : ''}">
            <i class="bi bi-cash-stack"></i> Cotisations
        </a>
        <a href="${pageContext.request.contextPath}/admin/amendes"
           class="${pageTitle == 'Gestion des Amendes' ? 'active' : ''}">
            <i class="bi bi-exclamation-circle"></i> Amendes
        </a>

        <div class="nav-section">Rapports</div>
        <a href="${pageContext.request.contextPath}/admin/cotisations?action=retard">
            <i class="bi bi-clock-history"></i> Retards
        </a>

        <div class="nav-section">Compte</div>
<a href="${pageContext.request.contextPath}/admin/changer-mot-de-passe"
   class="${pageTitle == 'Changer Mot de Passe' ? 'active' : ''}">
    <i class="bi bi-key"></i> Changer Mot de Passe
</a>
<a href="${pageContext.request.contextPath}/logout">
    <i class="bi bi-box-arrow-left"></i> Déconnexion
</a>
    </nav>
</div>

<!-- TOPBAR -->
<div class="topbar">
    <div class="topbar-left">${pageTitle}</div>
    <div class="topbar-right">
        <div class="dropdown">
            <div class="topbar-user" onclick="toggleDropdown()">
                <div class="topbar-avatar">
                    ${membreNom.substring(0,1)}
                </div>
                <span>${membreNom}</span>
                <i class="bi bi-chevron-down" style="font-size:11px;"></i>
            </div>
            <div class="dropdown-menu" id="userDropdown">
                <div class="dropdown-item" style="color:#888;font-size:11px;cursor:default;">
                    <i class="bi bi-shield-check"></i> Administrateur
                </div>
                <div class="dropdown-divider"></div>
                <a class="dropdown-item" href="${pageContext.request.contextPath}/logout"
                   style="color:#e74c3c;">
                    <i class="bi bi-box-arrow-left"></i> Déconnexion
                </a>
            </div>
        </div>
    </div>
</div>

<script>
function toggleDropdown() {
    document.getElementById('userDropdown').classList.toggle('show');
}
document.addEventListener('click', function(e) {
    if (!e.target.closest('.dropdown')) {
        document.getElementById('userDropdown').classList.remove('show');
    }
});
</script>