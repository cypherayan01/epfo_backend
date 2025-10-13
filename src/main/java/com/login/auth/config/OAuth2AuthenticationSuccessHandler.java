package com.login.auth.config;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.login.auth.security.JwtHelper;
import com.login.auth.service.UserService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class OAuth2AuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private JwtHelper jwtHelper;

    private static final String FRONTEND_REDIRECT = "http://localhost:4200/oauth2/redirect";

    @Autowired
    private UserService userService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {
        Object principal = authentication.getPrincipal();
        String email = null;

        if (principal instanceof DefaultOidcUser oidcUser) {
            email = oidcUser.getEmail();
        } else if (principal instanceof OAuth2User oauth2User) {
            email = (String) oauth2User.getAttributes().get("email");
            if (email == null) {
                email = (String) oauth2User.getAttributes().get("userPrincipalName");
            }
        }

        if (email == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Email not found in OAuth2 provider response");
            return;
        }

        UserDetails userDetails = userService.findByEmail(email).map(u -> u).orElse(null);
        if (userDetails == null) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "User not found after OAuth2 login");
            return;
        }

        String token = jwtHelper.generateToken(userDetails);

        String targetUrl = FRONTEND_REDIRECT + "?token=" + URLEncoder.encode(token, StandardCharsets.UTF_8);

        new DefaultRedirectStrategy().sendRedirect(request, response, targetUrl);
    }
}
