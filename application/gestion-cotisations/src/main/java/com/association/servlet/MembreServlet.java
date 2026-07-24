package com.association.servlet;

import com.association.model.Membre;
import com.association.service.MembreService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/membres")
public class MembreServlet extends HttpServlet {

    private MembreService membreService = new MembreService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "liste";

        switch (action) {
            case "liste":
                listerMembres(request, response);
                break;
            case "nouveau":
                request.getRequestDispatcher("/views/admin/nouveau_membre.jsp")
                       .forward(request, response);
                break;
            case "modifier":
                afficherModifier(request, response);
                break;
            case "supprimer":
                supprimerMembre(request, response);
                break;
            case "toggle":
                toggleStatut(request, response);
                break;
            default:
                listerMembres(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        switch (action) {
            case "ajouter":
                ajouterMembre(request, response);
                break;
            case "modifier":
                modifierMembre(request, response);
                break;
            default:
                listerMembres(request, response);
        }
    }

    private void listerMembres(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Pagination
        int page = 1;
        String pageParam = request.getParameter("page");
        if (pageParam != null && !pageParam.isEmpty()) {
            try { page = Integer.parseInt(pageParam); } catch (Exception e) { page = 1; }
        }
        if (page < 1) page = 1;

        String recherche = request.getParameter("recherche");

        if (recherche != null && !recherche.trim().isEmpty()) {
            // Recherche avec pagination
            int totalPages = membreService.getNombrePagesRecherche(recherche.trim());
            if (page > totalPages && totalPages > 0) page = totalPages;
            request.setAttribute("membres",
                membreService.rechercherPagines(recherche.trim(), page));
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("recherche", recherche);
        } else {
            // Liste normale avec pagination
            int totalPages = membreService.getNombrePages();
            if (page > totalPages && totalPages > 0) page = totalPages;
            request.setAttribute("membres",
                membreService.getMembresPagines(page));
            request.setAttribute("totalPages", totalPages);
        }

        request.setAttribute("pageActuelle", page);
        request.setAttribute("taillePage", MembreService.TAILLE_PAGE);
        request.setAttribute("totalMembres", membreService.getTousMembres().size());

        request.getRequestDispatcher("/views/admin/membres.jsp")
               .forward(request, response);
    }

    private void afficherModifier(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Long id = Long.parseLong(request.getParameter("id"));
        Membre membre = membreService.findById(id);
        if (membre == null) {
            response.sendRedirect(request.getContextPath() + "/admin/membres");
            return;
        }
        request.setAttribute("membre", membre);
        request.getRequestDispatcher("/views/admin/modifier_membre.jsp")
               .forward(request, response);
    }

    private void ajouterMembre(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String prenom = request.getParameter("prenom");
            String nom = request.getParameter("nom");
            String email = request.getParameter("email");
            String dateNaissance = request.getParameter("dateNaissance");
            String dateAdhesion = request.getParameter("dateAdhesion");
            String motDePasse = request.getParameter("motDePasse");

            membreService.ajouterMembre(prenom, nom, email,
                                        dateNaissance, dateAdhesion, motDePasse);
            request.getSession().setAttribute("succes", "Membre ajouté avec succès !");
            response.sendRedirect(request.getContextPath() + "/admin/membres");

        } catch (Exception e) {
            request.setAttribute("erreur", e.getMessage());
            request.getRequestDispatcher("/views/admin/nouveau_membre.jsp")
                   .forward(request, response);
        }
    }

    private void modifierMembre(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            String prenom = request.getParameter("prenom");
            String nom = request.getParameter("nom");
            String email = request.getParameter("email");
            String dateNaissance = request.getParameter("dateNaissance");

            membreService.modifierMembre(id, prenom, nom, email, dateNaissance);
            request.getSession().setAttribute("succes", "Membre modifié avec succès !");
            response.sendRedirect(request.getContextPath() + "/admin/membres");

        } catch (Exception e) {
            request.setAttribute("erreur", e.getMessage());
            request.getRequestDispatcher("/views/admin/modifier_membre.jsp")
                   .forward(request, response);
        }
    }

    private void supprimerMembre(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            membreService.supprimerMembre(id);
            request.getSession().setAttribute("succes", "Membre supprimé avec succès !");
        } catch (Exception e) {
            request.getSession().setAttribute("erreur", e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/admin/membres");
    }

    private void toggleStatut(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            membreService.toggleStatut(id);
            request.getSession().setAttribute("succes", "Statut modifié avec succès !");
        } catch (Exception e) {
            request.getSession().setAttribute("erreur", e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/admin/membres");
    }
}