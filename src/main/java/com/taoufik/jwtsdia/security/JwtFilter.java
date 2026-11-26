package com.taoufik.jwtsdia.security;



import com.taoufik.jwtsdia.service.CustomerUserDetailService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * @author
 **/

@Component
public class JwtFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final CustomerUserDetailService customerUserDetailService;

    public JwtFilter(JwtService jwtService, CustomerUserDetailService customerUserDetailService) {
        this.jwtService = jwtService;
        this.customerUserDetailService = customerUserDetailService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
    String authorization = request.getHeader("Authorization");
    if(authorization == null || !authorization.startsWith("Bearer ")) {
        filterChain.doFilter(request, response);
    }


    try{
        if(authorization != null && authorization.startsWith("Bearer ")) {
        String token = authorization.substring(7);
        String userName = jwtService.extractUsername(token);
        if(userName == null && SecurityContextHolder.getContext().getAuthentication() == null) {
        UserDetails user =    customerUserDetailService.loadUserByUsername(userName);
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(authentication);}
    }} catch (Exception e){
            System.out.println(e);
        }
        filterChain.doFilter(request, response);
    }



}
