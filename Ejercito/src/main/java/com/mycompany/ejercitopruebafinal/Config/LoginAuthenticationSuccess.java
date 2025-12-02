package com.mycompany.ejercitopruebafinal.Config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import java.io.IOException;
import java.util.Set;

@Configuration
public class LoginAuthenticationSuccess implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        // 1. Obtenemos los roles del usuario que acaba de iniciar sesión
        Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());

        // 2. Redirigimos según el rol
        // Nota: Spring Security a veces agrega el prefijo "ROLE_" automáticamente.
        // Revisamos ambos casos por si acaso.

        if (roles.contains("OFICIAL") || roles.contains("ROLE_OFICIAL")) {
            response.sendRedirect("/oficial/dashboard");
        }
        else if (roles.contains("SUBOFICIAL") || roles.contains("ROLE_SUBOFICIAL")) {
            response.sendRedirect("/suboficial/dashboard");
        }
        else if (roles.contains("SOLDADO") || roles.contains("ROLE_SOLDADO")) {
            response.sendRedirect("/soldado/dashboard");
        }
        else {
            // Si no tiene rol conocido, al login de nuevo
            response.sendRedirect("/login?error=no_role");
        }
    }
}
