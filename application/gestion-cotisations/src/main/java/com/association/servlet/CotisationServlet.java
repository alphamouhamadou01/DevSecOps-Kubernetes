package com.association.servlet;

import com.association.service.CotisationService;
import com.association.service.MembreService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/cotisations")
public class CotisationServlet extends HttpServlet {

    private CotisationService cotisationService = new CotisationService();
    private MembreService membreService = new MembreService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "liste";

        switch (action) {
            case "liste":
                listerCotisations(request, response);
                break;
            case "retard":
                listerEnRetard(request, response);
                break;
            case "nouvelle":
                request.setAttribute("membres", membreService.getMembresActifs());
                request.getRequestDispatcher("/views/admin/nouvelle_cotisation.jsp")
                       .forward(request, response);
                break;
            default:
                listerCotisations(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        switch (action) {
            case "enregistrer":
                enregistrerCotisation(request, response);
                break;
            case "marquerRetard":
                marquerEnRetard(request, response);
                break;
            default:
                listerCotisations(request, response);
        }
    }

    private void listerCotisations(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String anneeParam = request.getParameter("annee");
        if (anneeParam != null && !anneeParam.isEmpty()) {
            int annee = Integer.parseInt(anneeParam);
            request.setAttribute("cotisations", cotisationService.getCotisationsByAnnee(annee));
            request.setAttribute("annee", annee);
        } else {
            request.setAttribute("cotisations", cotisationService.getToutesCotisations());
        }
        request.getRequestDispatcher("/views/admin/cotisations.jsp")
               .forward(request, response);
    }

    private void listerEnRetard(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("cotisations", cotisationService.getCotisationsEnRetard());
        request.getRequestDispatcher("/views/admin/cotisations_retard.jsp")
               .forward(request, response);
    }

    private void enregistrerCotisation(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            Long membreId = Long.parseLong(request.getParameter("membreId"));
            int mois = Integer.parseInt(request.getParameter("mois"));
            int annee = Integer.parseInt(request.getParameter("annee"));
            String modePaiement = request.getParameter("modePaiement");
            String statut = request.getParameter("statut");

            cotisationService.enregistrerCotisation(membreId, mois, annee, modePaiement, statut);
            request.getSession().setAttribute("succes", "Cotisation enregistrée avec succès !");
            response.sendRedirect(request.getContextPath() + "/admin/cotisations");

        } catch (Exception e) {
            request.getSession().setAttribute("erreur", e.getMessage());
            response.sendRedirect(request.getContextPath() + "/admin/cotisations");
        }
    }

    private void marquerEnRetard(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            Long cotisationId = Long.parseLong(request.getParameter("id"));
            cotisationService.marquerEnRetard(cotisationId);
            request.getSession().setAttribute("succes", "Cotisation marquée en retard !");
        } catch (Exception e) {
            request.getSession().setAttribute("erreur", e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/admin/cotisations");
    }
}