package com.association.servlet;

import com.association.service.AmendeService;
import com.association.service.CotisationService;
import com.association.service.MembreService;
import com.association.model.Cotisation;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin/dashboard")
public class DashboardAdminServlet extends HttpServlet {

    private MembreService membreService = new MembreService();
    private CotisationService cotisationService = new CotisationService();
    private AmendeService amendeService = new AmendeService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Statistiques
            long totalMembres = membreService.countActifs();
            long cotisationsEnRetard = cotisationService.countEnRetard();
            long cotisationsPayees = cotisationService.countPayees();
            long amendesNonPayees = amendeService.countNonPayees();

            request.setAttribute("totalMembres", totalMembres);
            request.setAttribute("cotisationsEnRetard", cotisationsEnRetard);
            request.setAttribute("cotisationsPayees", cotisationsPayees);
            request.setAttribute("amendesNonPayees", amendesNonPayees);
            request.setAttribute("derniersMembres", membreService.getTousMembres());
            request.setAttribute("dernieresCotisations", cotisationService.getToutesCotisations());

            // Données graphique camembert
            long cotisationsEnAttente = cotisationService.countEnAttente();
            request.setAttribute("cotisationsEnAttente", cotisationsEnAttente);

            // Données graphique barres — cotisations par mois (année courante)
            int anneeActuelle = java.time.LocalDate.now().getYear();
            long[] cotisationsParMois = new long[12];
            List<Cotisation> toutesLesCotisations = cotisationService.getToutesCotisations();

            for (Cotisation c : toutesLesCotisations) {
                if (c.getAnnee() == anneeActuelle && c.getStatut() == Cotisation.Statut.PAYE) {
                    cotisationsParMois[c.getMois() - 1]++;
                }
            }

            StringBuilder sbMois = new StringBuilder("[");
            for (int i = 0; i < 12; i++) {
                sbMois.append(cotisationsParMois[i]);
                if (i < 11) sbMois.append(",");
            }
            sbMois.append("]");

            request.setAttribute("cotisationsParMois", sbMois.toString());
            request.setAttribute("anneeActuelle", anneeActuelle);

            request.getRequestDispatcher("/views/admin/dashboard.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur : " + e.getMessage());
            request.getRequestDispatcher("/views/admin/dashboard.jsp")
                   .forward(request, response);
        }
    }
}