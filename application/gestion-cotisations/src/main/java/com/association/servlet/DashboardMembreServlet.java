package com.association.servlet;

import com.association.model.Membre;
import com.association.service.AmendeService;
import com.association.service.CotisationService;
import com.association.service.MembreService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/membre/dashboard")
public class DashboardMembreServlet extends HttpServlet {

    private MembreService membreService = new MembreService();
    private CotisationService cotisationService = new CotisationService();
    private AmendeService amendeService = new AmendeService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            HttpSession session = request.getSession();
            Membre membreConnecte = (Membre) session.getAttribute("membreConnecte");
            Long membreId = membreConnecte.getId();

            // Données du membre connecté
            request.setAttribute("cotisations",
                cotisationService.getHistoriqueMembre(membreId));
            request.setAttribute("amendes",
                amendeService.getAmendesMembre(membreId));
            request.setAttribute("amendesNonPayees",
                amendeService.getAmendesNonPayeesMembre(membreId));
            request.setAttribute("totalCotisations",
                cotisationService.getHistoriqueMembre(membreId).size());
            request.setAttribute("totalAmendes",
                amendeService.getAmendesNonPayeesMembre(membreId).size());

            request.getRequestDispatcher("/views/membre/dashboard.jsp")
                   .forward(request, response);

        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur : " + e.getMessage());
            request.getRequestDispatcher("/views/membre/dashboard.jsp")
                   .forward(request, response);
        }
    }
}