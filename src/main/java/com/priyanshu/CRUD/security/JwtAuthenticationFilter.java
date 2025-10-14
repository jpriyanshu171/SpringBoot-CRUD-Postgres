package com.priyanshu.CRUD.security;

import com.priyanshu.CRUD.service.serviceImpl.CustomUserDetailsService;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

        private final JwtUtil jwtUtil;
        private final CustomUserDetailsService userDetailsService;

        public JwtAuthenticationFilter(JwtUtil jwtUtil, CustomUserDetailsService userDetailsService) {
                this.jwtUtil = jwtUtil;
                this.userDetailsService = userDetailsService;
        }

        @Override
        protected void doFilterInternal(HttpServletRequest request,
                                        HttpServletResponse response,
                                        FilterChain filterChain)
                throws ServletException, IOException {

                String path = request.getServletPath();
                if (path.startsWith("/auth") || path.startsWith("/user/register")) {
                        filterChain.doFilter(request, response);
                        return;
                }

                final String authHeader = request.getHeader("Authorization");
                System.out.println("Auth Header: " + authHeader); // 👀 debug log

                String username = null;
                String token = null;

                if (authHeader != null && authHeader.startsWith("Bearer ")) {
                        token = authHeader.substring(7).trim(); // removes any extra spaces
                        try {
                                username = jwtUtil.extractUsername(token);
                        } catch (Exception e) {
                                System.out.println("Invalid token: " + e.getMessage());
                        }
                }


                if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                        UserDetails ud = userDetailsService.loadUserByUsername(username);

                        if (jwtUtil.validateToken(token, ud.getUsername())) {
                                UsernamePasswordAuthenticationToken authenticationToken =
                                        new UsernamePasswordAuthenticationToken(ud, null, ud.getAuthorities());
                                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
                                System.out.println("✅ Authenticated user: " + username);
                        } else {
                                System.out.println("❌ Invalid JWT Token for user: " + username);
                        }
                }

                filterChain.doFilter(request, response);
        }
}
