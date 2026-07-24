package com.association.filter;

import com.association.model.Membre;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);

        boolean connecte = (session != null && session.getAttribute("membreConnecte") != null);

        if (!connecte) {
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
            return;
        }

        // Vérifier le rôle pour les URLs admin
        String uri = httpRequest.getRequestURI();
        if (uri.contains("/admin/")) {
            Membre membre = (Membre) session.getAttribute("membreConnecte");
            if (membre.getRole() != Membre.Role.ADMIN) {
                httpResponse.sendRedirect(httpRequest.getContextPath() + "/membre/dashboard");
                return;
            }
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}