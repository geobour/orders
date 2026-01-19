//package com.project.orders.security;
//
//import com.project.orders.repository.BlacklistedTokenRepository;
//import jakarta.servlet.*;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.stereotype.Component;
//
//import java.io.IOException;
//
//@Component
//public class JwtFilter implements Filter {
//
//    private final JwtUtil jwtUtil;
//    private final BlacklistedTokenRepository blacklistRepo;
//
//    public JwtFilter(JwtUtil jwtUtil, BlacklistedTokenRepository blacklistRepo) {
//        this.jwtUtil = jwtUtil;
//        this.blacklistRepo = blacklistRepo;
//    }
//
//    @Override
//    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
//            throws IOException, ServletException {
//
//        HttpServletRequest http = (HttpServletRequest) request;
//        HttpServletResponse res = (HttpServletResponse) response;
//
//        String uri = http.getRequestURI();
//
//        // Skip login/register endpoints
//        if (uri.startsWith("/api/auth")) {
//            chain.doFilter(request, response);
//            return;
//        }
//
//        String authHeader = http.getHeader("Authorization");
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            res.getWriter().write("Missing Authorization header");
//            return;
//        }
//
//        String token = authHeader.substring(7);
//        if (!jwtUtil.isTokenValid(token) || blacklistRepo.existsByToken(token)) {
//            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            res.getWriter().write("Invalid or blacklisted token");
//            return;
//        }
//
//        chain.doFilter(request, response);
//    }
//
//
//}
