package com.association.servlet;

import com.association.model.Membre;
import com.association.service.MembreService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private MembreService membreService = new MembreService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Si déjà connecté, rediriger
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("membreConnecte") != null) {
            Membre membre = (Membre) session.getAttribute("membreConnecte");
            if (membre.getRole() == Membre.Role.ADMIN) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/membre/dashboard");
            }
            return;
        }
        request.getRequestDispatcher("/views/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");

        // Validation basique
        if (email == null || email.trim().isEmpty() ||
            motDePasse == null || motDePasse.trim().isEmpty()) {
            request.setAttribute("erreur", "Email et mot de passe obligatoires !");
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
            return;
        }

        try {
            Membre membre = membreService.authentifier(email.trim(), motDePasse);
            if (membre == null) {
                request.setAttribute("erreur", "Email ou mot de passe incorrect !");
                request.getRequestDispatcher("/views/login.jsp").forward(request, response);
                return;
            }

            // Créer la session
            HttpSession session = request.getSession();
            session.setAttribute("membreConnecte", membre);
            session.setAttribute("membreId", membre.getId());
            session.setAttribute("membreNom", membre.getNomComplet());
            session.setAttribute("membreRole", membre.getRole().toString());
            session.setMaxInactiveInterval(30 * 60); // 30 minutes

            // Rediriger selon le rôle
            if (membre.getRole() == Membre.Role.ADMIN) {
                response.sendRedirect(request.getContextPath() + "/admin/dashboard");
            } else {
                response.sendRedirect(request.getContextPath() + "/membre/dashboard");
            }

        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur lors de la connexion : " + e.getMessage());
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
        }
    }
}