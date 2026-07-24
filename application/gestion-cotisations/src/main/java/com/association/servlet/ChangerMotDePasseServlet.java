package com.association.servlet;

import com.association.model.Membre;
import com.association.service.MembreService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/membre/changer-mot-de-passe")
public class ChangerMotDePasseServlet extends HttpServlet {

    private MembreService membreService = new MembreService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/views/membre/changer_mot_de_passe.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Membre membre = (Membre) session.getAttribute("membreConnecte");

        String ancienMdp = request.getParameter("ancienMotDePasse");
        String nouveauMdp = request.getParameter("nouveauMotDePasse");
        String confirmerMdp = request.getParameter("confirmerMotDePasse");

        // Validation
        if (ancienMdp == null || ancienMdp.trim().isEmpty() ||
            nouveauMdp == null || nouveauMdp.trim().isEmpty() ||
            confirmerMdp == null || confirmerMdp.trim().isEmpty()) {
            request.setAttribute("erreur", "Tous les champs sont obligatoires !");
            request.getRequestDispatcher("/views/membre/changer_mot_de_passe.jsp")
                   .forward(request, response);
            return;
        }

        if (!nouveauMdp.equals(confirmerMdp)) {
            request.setAttribute("erreur", "Les mots de passe ne correspondent pas !");
            request.getRequestDispatcher("/views/membre/changer_mot_de_passe.jsp")
                   .forward(request, response);
            return;
        }

        if (nouveauMdp.length() < 6) {
            request.setAttribute("erreur", "Le mot de passe doit contenir au moins 6 caractères !");
            request.getRequestDispatcher("/views/membre/changer_mot_de_passe.jsp")
                   .forward(request, response);
            return;
        }

        try {
            membreService.changerMotDePasse(membre.getId(), ancienMdp, nouveauMdp);
            session.setAttribute("succes", "Mot de passe changé avec succès !");
            response.sendRedirect(request.getContextPath() + "/membre/dashboard");
        } catch (Exception e) {
            request.setAttribute("erreur", e.getMessage());
            request.getRequestDispatcher("/views/membre/changer_mot_de_passe.jsp")
                   .forward(request, response);
        }
    }
}