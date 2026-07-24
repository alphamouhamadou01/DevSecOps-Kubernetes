<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Tableau de bord Admin"/>
<%@ include file="/WEB-INF/includes/sidebar_admin.jsp" %>

<div class="main-content">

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
    </c:if>

    <!-- Stats -->
    <div style="display:grid;grid-template-columns:repeat(4,1fr);gap:16px;margin-bottom:24px;">
        <div class="stat-card">
            <div class="stat-card-info">
                <h3>${totalMembres}</h3>
                <p>Membres Actifs</p>
            </div>
            <div class="stat-card-icon stat-icon-blue">
                <i class="bi bi-people"></i>
            </div>
        </div>
        <div class="stat-card">
            <div class="stat-card-info">
                <h3>${cotisationsPayees}</h3>
                <p>Cotisations Payées</p>
            </div>
            <div class="stat-card-icon stat-icon-green">
                <i class="bi bi-cash-stack"></i>
            </div>
        </div>
        <div class="stat-card">
            <div class="stat-card-info">
                <h3>${cotisationsEnRetard}</h3>
                <p>Cotisations en Retard</p>
            </div>
            <div class="stat-card-icon stat-icon-red">
                <i class="bi bi-clock-history"></i>
            </div>
        </div>
        <div class="stat-card">
            <div class="stat-card-info">
                <h3>${amendesNonPayees}</h3>
                <p>Amendes Non Payées</p>
            </div>
            <div class="stat-card-icon stat-icon-orange">
                <i class="bi bi-exclamation-circle"></i>
            </div>
        </div>
    </div>

    <!-- Graphiques -->
    <div style="display:grid;grid-template-columns:2fr 1fr;gap:24px;margin-bottom:24px;">

        <!-- Graphique barres -->
        <div class="card">
            <div class="card-header">
                <h5>Cotisations Payées par Mois (${anneeActuelle})</h5>
            </div>
            <div class="card-body">
                <canvas id="chartBarres" height="100"></canvas>
            </div>
        </div>

        <!-- Graphique camembert -->
        <div class="card">
            <div class="card-header">
                <h5>Répartition des Cotisations</h5>
            </div>
            <div class="card-body">
                <canvas id="chartCamembert" height="200"></canvas>
            </div>
        </div>

    </div>

    <!-- Actions rapides -->
    <div class="card" style="margin-bottom:24px;">
        <div class="card-header">
            <h5>Actions rapides</h5>
        </div>
        <div class="card-body" style="display:flex;gap:10px;flex-wrap:wrap;">
            <a href="${pageContext.request.contextPath}/admin/membres?action=nouveau"
               class="btn btn-primary">
                <i class="bi bi-person-plus"></i> Nouveau Membre
            </a>
            <a href="${pageContext.request.contextPath}/admin/cotisations?action=nouvelle"
               class="btn btn-success">
                <i class="bi bi-plus-circle"></i> Nouvelle Cotisation
            </a>
            <a href="${pageContext.request.contextPath}/admin/amendes?action=genererAuto"
               class="btn btn-warning">
                <i class="bi bi-lightning"></i> Générer Amendes
            </a>
            <a href="${pageContext.request.contextPath}/admin/cotisations?action=retard"
               class="btn btn-danger">
                <i class="bi bi-clock-history"></i> Voir Retards
            </a>
        </div>
    </div>

    <!-- Tableaux -->
    <div style="display:grid;grid-template-columns:1fr 1fr;gap:24px;">

        <!-- Derniers membres -->
        <div class="card">
            <div class="card-header">
                <h5>Derniers Membres</h5>
                <a href="${pageContext.request.contextPath}/admin/membres"
                   class="btn btn-outline btn-sm">Voir tout</a>
            </div>
            <div class="card-body-p0">
                <table class="table">
                    <thead>
                        <tr>
                            <th>Numéro</th>
                            <th>Nom</th>
                            <th>Statut</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="membre" items="${derniersMembres}" end="4">
                            <tr>
                                <td><span class="badge badge-secondary">${membre.numero}</span></td>
                                <td>
                                    <div style="font-weight:500;">${membre.nomComplet}</div>
                                    <div style="font-size:12px;color:#888;">${membre.email}</div>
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
                            </tr>
                        </c:forEach>
                        <c:if test="${empty derniersMembres}">
                            <tr>
                                <td colspan="3" class="empty-state">
                                    Aucun membre enregistré
                                </td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>

        <!-- Dernières cotisations -->
        <div class="card">
            <div class="card-header">
                <h5>Dernières Cotisations</h5>
                <a href="${pageContext.request.contextPath}/admin/cotisations"
                   class="btn btn-outline btn-sm">Voir tout</a>
            </div>
            <div class="card-body-p0">
                <table class="table">
                    <thead>
                        <tr>
                            <th>Membre</th>
                            <th>Période</th>
                            <th>Statut</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="cotisation" items="${dernieresCotisations}" end="4">
                            <tr>
                                <td style="font-weight:500;">${cotisation.membre.nomComplet}</td>
                                <td>${cotisation.mois}/${cotisation.annee}</td>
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
                        <c:if test="${empty dernieresCotisations}">
                            <tr>
                                <td colspan="3" class="empty-state">
                                    Aucune cotisation
                                </td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>

    </div>

</div>

<!-- Chart.js -->
<script src="https://cdn.jsdelivr.net/npm/chart.js@4.4.0/dist/chart.umd.min.js"></script>
<script>
    // Graphique barres
    const ctxBarres = document.getElementById('chartBarres').getContext('2d');
    new Chart(ctxBarres, {
        type: 'bar',
        data: {
            labels: ['Jan', 'Fév', 'Mar', 'Avr', 'Mai', 'Jun',
                     'Jul', 'Aoû', 'Sep', 'Oct', 'Nov', 'Déc'],
            datasets: [{
                label: 'Cotisations payées',
                data: ${cotisationsParMois},
                backgroundColor: 'rgba(79, 142, 247, 0.8)',
                borderColor: 'rgba(79, 142, 247, 1)',
                borderWidth: 1,
                borderRadius: 4
            }]
        },
        options: {
            responsive: true,
            plugins: {
                legend: { display: false }
            },
            scales: {
                y: {
                    beginAtZero: true,
                    ticks: { stepSize: 1 },
                    grid: { color: 'rgba(0,0,0,0.05)' }
                },
                x: {
                    grid: { display: false }
                }
            }
        }
    });

    // Graphique camembert
    const ctxCamembert = document.getElementById('chartCamembert').getContext('2d');
    new Chart(ctxCamembert, {
        type: 'doughnut',
        data: {
            labels: ['Payées', 'En Retard', 'En Attente'],
            datasets: [{
                data: [${cotisationsPayees}, ${cotisationsEnRetard}, ${cotisationsEnAttente}],
                backgroundColor: [
                    'rgba(39, 174, 96, 0.8)',
                    'rgba(231, 76, 60, 0.8)',
                    'rgba(230, 126, 34, 0.8)'
                ],
                borderColor: [
                    'rgba(39, 174, 96, 1)',
                    'rgba(231, 76, 60, 1)',
                    'rgba(230, 126, 34, 1)'
                ],
                borderWidth: 2
            }]
        },
        options: {
            responsive: true,
            plugins: {
                legend: {
                    position: 'bottom',
                    labels: { font: { size: 12 } }
                }
            },
            cutout: '65%'
        }
    });
</script>

<%@ include file="/WEB-INF/includes/footer2.jsp" %>