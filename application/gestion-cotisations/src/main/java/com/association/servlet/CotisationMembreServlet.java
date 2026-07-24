package com.association.servlet;

import com.association.model.Membre;
import com.association.service.CotisationService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/membre/cotisations")
public class CotisationMembreServlet extends HttpServlet {

    private CotisationService cotisationService = new CotisationService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        Membre membre = (Membre) session.getAttribute("membreConnecte");

        request.setAttribute("cotisations",
            cotisationService.getHistoriqueMembre(membre.getId()));

        request.getRequestDispatcher("/views/membre/cotisations.jsp")
               .forward(request, response);
    }
}