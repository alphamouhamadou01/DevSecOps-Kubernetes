<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Erreur serveur</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container text-center mt-5">
    <div class="display-1 text-warning fw-bold">500</div>
    <h2 class="mb-3">Erreur interne du serveur</h2>
    <p class="text-muted">Une erreur inattendue s'est produite.</p>
    <a href="${pageContext.request.contextPath}/login" class="btn btn-primary">
        <i class="bi bi-house me-2"></i>Retour à l'accueil
    </a>
</div>
</body>
</html>