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
        <small>Espace Membre</small>
    </div>
    <nav class="sidebar-nav">
        <div class="nav-section">Mon Espace</div>
        <a href="${pageContext.request.contextPath}/membre/dashboard"
           class="${pageTitle == 'Mon Tableau de bord' ? 'active' : ''}">
            <i class="bi bi-grid-1x2"></i> Tableau de bord
        </a>
        <a href="${pageContext.request.contextPath}/membre/cotisations"
           class="${pageTitle == 'Mes Cotisations' ? 'active' : ''}">
            <i class="bi bi-cash-stack"></i> Mes Cotisations
        </a>
        <a href="${pageContext.request.contextPath}/membre/amendes"
           class="${pageTitle == 'Mes Amendes' ? 'active' : ''}">
            <i class="bi bi-exclamation-circle"></i> Mes Amendes
        </a>

        <div class="nav-section">Compte</div>
<a href="${pageContext.request.contextPath}/membre/profil"
   class="${pageTitle == 'Mon Profil' ? 'active' : ''}">
    <i class="bi bi-person-circle"></i> Mon Profil
</a>
<a href="${pageContext.request.contextPath}/membre/changer-mot-de-passe"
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
                <div class="topbar-avatar" style="background:#27ae60;">
                    ${membreNom.substring(0,1)}
                </div>
                <span>${membreNom}</span>
                <i class="bi bi-chevron-down" style="font-size:11px;"></i>
            </div>
            <div class="dropdown-menu" id="userDropdown">
                <div class="dropdown-item" style="color:#888;font-size:11px;cursor:default;">
                    <i class="bi bi-person-check"></i> Membre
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