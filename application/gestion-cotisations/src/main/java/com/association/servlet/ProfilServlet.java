package com.association.servlet;

import com.association.model.Membre;
import com.association.service.MembreService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/membre/profil")
public class ProfilServlet extends HttpServlet {

    private MembreService membreService = new MembreService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Membre membre = (Membre) session.getAttribute("membreConnecte");

        // Recharger les données fraîches depuis la base
        Membre membreFrais = membreService.findById(membre.getId());
        request.setAttribute("membre", membreFrais);

        request.getRequestDispatcher("/views/membre/profil.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Membre membre = (Membre) session.getAttribute("membreConnecte");

        String prenom = request.getParameter("prenom");
        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        String dateNaissance = request.getParameter("dateNaissance");

        // Validation
        if (prenom == null || prenom.trim().isEmpty() ||
            nom == null || nom.trim().isEmpty() ||
            email == null || email.trim().isEmpty()) {
            request.setAttribute("erreur", "Tous les champs obligatoires doivent être remplis !");
            Membre membreFrais = membreService.findById(membre.getId());
            request.setAttribute("membre", membreFrais);
            request.getRequestDispatcher("/views/membre/profil.jsp")
                   .forward(request, response);
            return;
        }

        try {
            Membre updated = membreService.modifierMembre(
                membre.getId(), prenom, nom, email, dateNaissance);

            // Mettre à jour la session
            session.setAttribute("membreConnecte", updated);
            session.setAttribute("membreNom", updated.getNomComplet());
            session.setAttribute("succes", "Profil mis à jour avec succès !");
            response.sendRedirect(request.getContextPath() + "/membre/profil");

        } catch (Exception e) {
            request.setAttribute("erreur", e.getMessage());
            Membre membreFrais = membreService.findById(membre.getId());
            request.setAttribute("membre", membreFrais);
            request.getRequestDispatcher("/views/membre/profil.jsp")
                   .forward(request, response);
        }
    }
}