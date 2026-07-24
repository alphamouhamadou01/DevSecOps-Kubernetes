package com.association.servlet;

import com.association.model.Cotisation;
import com.association.service.CotisationService;
import com.association.util.PDFUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/pdf")
public class PDFServlet extends HttpServlet {

    private CotisationService cotisationService = new CotisationService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String type = request.getParameter("type");
        String id = request.getParameter("id");

        if ("recu".equals(type) && id != null) {
            try {
                Long cotisationId = Long.parseLong(id);
                Cotisation cotisation = cotisationService.findById(cotisationId);

                if (cotisation == null) {
                    response.sendRedirect(request.getContextPath() + "/admin/cotisations");
                    return;
                }

                byte[] pdf = PDFUtil.genererRecuCotisation(cotisation);

                String filename = "recu_cotisation_" +
                    cotisation.getMembre().getNumero() + "_" +
                    cotisation.getMois() + "_" +
                    cotisation.getAnnee() + ".pdf";

                response.setContentType("application/pdf");
                response.setHeader("Content-Disposition",
                    "attachment; filename=\"" + filename + "\"");
                response.setContentLength(pdf.length);
                response.getOutputStream().write(pdf);
                response.getOutputStream().flush();

            } catch (Exception e) {
                request.getSession().setAttribute("erreur",
                    "Erreur génération PDF : " + e.getMessage());
                response.sendRedirect(request.getContextPath() + "/admin/cotisations");
            }
        }
    }
}