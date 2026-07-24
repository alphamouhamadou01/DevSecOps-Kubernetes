package com.association.servlet;

import com.association.service.AmendeService;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/amendes")
public class AmendeServlet extends HttpServlet {

    private AmendeService amendeService = new AmendeService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "liste";

        switch (action) {
            case "liste":
                listerAmendes(request, response);
                break;
            case "genererAuto":
                genererAmendesAuto(request, response);
                break;
            default:
                listerAmendes(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        switch (action) {
            case "payer":
                payerAmende(request, response);
                break;
            case "generer":
                genererAmende(request, response);
                break;
            default:
                listerAmendes(request, response);
        }
    }

    private void listerAmendes(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("amendes", amendeService.getToutesAmendes());
        request.setAttribute("amendesNonPayees", amendeService.getToutesAmendesNonPayees());
        request.getRequestDispatcher("/views/admin/amendes.jsp")
               .forward(request, response);
    }

    private void payerAmende(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            Long amendeId = Long.parseLong(request.getParameter("id"));
            amendeService.payerAmende(amendeId);
            request.getSession().setAttribute("succes", "Amende payée avec succès !");
        } catch (Exception e) {
            request.getSession().setAttribute("erreur", e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/admin/amendes");
    }

    private void genererAmende(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            Long cotisationId = Long.parseLong(request.getParameter("cotisationId"));
            amendeService.genererAmende(cotisationId);
            request.getSession().setAttribute("succes", "Amende générée avec succès !");
        } catch (Exception e) {
            request.getSession().setAttribute("erreur", e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/admin/amendes");
    }

    private void genererAmendesAuto(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        try {
            int count = amendeService.genererAmendesAutomatiques();
            request.getSession().setAttribute("succes",
                count + " amende(s) générée(s) automatiquement !");
        } catch (Exception e) {
            request.getSession().setAttribute("erreur", e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/admin/amendes");
    }
}