package com.association.servlet;

import com.association.model.Membre;
import com.association.service.AmendeService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/membre/amendes")
public class AmendeMembreServlet extends HttpServlet {

    private AmendeService amendeService = new AmendeService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Membre membre = (Membre) session.getAttribute("membreConnecte");

        request.setAttribute("amendes",
            amendeService.getAmendesMembre(membre.getId()));

        request.getRequestDispatcher("/views/membre/amendes.jsp")
               .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("payer".equals(action)) {
            try {
                Long amendeId = Long.parseLong(request.getParameter("id"));
                amendeService.payerAmende(amendeId);
                request.getSession().setAttribute("succes", "Amende payée avec succès !");
            } catch (Exception e) {
                request.getSession().setAttribute("erreur", e.getMessage());
            }
        }
        response.sendRedirect(request.getContextPath() + "/membre/amendes");
    }
}