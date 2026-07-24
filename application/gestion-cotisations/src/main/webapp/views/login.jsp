<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Connexion - Gestion Cotisations</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>

<div class="login-page">
    <div class="login-box">

        <!-- Header -->
        <div class="login-header">
            <h3>Gestion Cotisations</h3>
            <p>Connectez-vous à votre espace</p>
        </div>

        <!-- Body -->
        <div class="login-body">

            <c:if test="${not empty erreur}">
                <div class="alert alert-danger">
                    <i class="bi bi-exclamation-circle"></i> ${erreur}
                </div>
            </c:if>

            <c:if test="${not empty succes}">
                <div class="alert alert-success">
                    <i class="bi bi-check-circle"></i> ${succes}
                </div>
            </c:if>

            <form method="post" action="${pageContext.request.contextPath}/login">

                <div class="form-group">
                    <label class="form-label">Adresse Email</label>
                    <input type="email" name="email" class="form-control"
                           placeholder="votre@email.com" required autofocus/>
                </div>

                <div class="form-group">
                    <label class="form-label">Mot de passe</label>
                    <div style="position:relative;">
                        <input type="password" name="motDePasse" id="motDePasse"
                               class="form-control" placeholder="••••••••" required
                               style="padding-right:40px;"/>
                        <button type="button" onclick="togglePassword()"
                                style="position:absolute;right:10px;top:50%;transform:translateY(-50%);
                                background:none;border:none;cursor:pointer;color:#888;padding:0;">
                            <i class="bi bi-eye" id="eyeIcon"></i>
                        </button>
                    </div>
                </div>

                <button type="submit" class="btn btn-primary"
                        style="width:100%;justify-content:center;padding:10px;margin-top:8px;">
                    Se connecter
                </button>

            </form>

        </div>

        <!-- Footer -->
        <div style="text-align:center;padding:16px;border-top:1px solid #e8ecf0;
                    font-size:12px;color:#aaa;">
            Association Gestion Cotisations &copy; 2026
        </div>

    </div>
</div>

<script>
function togglePassword() {
    const input = document.getElementById('motDePasse');
    const icon = document.getElementById('eyeIcon');
    if (input.type === 'password') {
        input.type = 'text';
        icon.className = 'bi bi-eye-slash';
    } else {
        input.type = 'password';
        icon.className = 'bi bi-eye';
    }
}
</script>

</body>
</html>