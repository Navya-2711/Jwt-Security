package com.nec.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter{
 
	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private CustomUserDetailsService userDetailsService;
	
	
	@Override
	protected void doFilterInternal(HttpServletRequest reqest,
			HttpServletResponse response,FilterChain filterChain) throws ServletException,IOException {
		
		String authHeader=reqest.getHeader("Authorization");
		String username=null;
		String jwt=null;
		
		if(authHeader !=null && authHeader.startsWith("Bearer")) {
			jwt=authHeader.substring(7);
			username=jwtUtil.extractUserName(jwt);
					
		}
		
		if(username !=null && SecurityContextHolder.getContext().getAuthentication()==null) {
			var userDetails=userDetailsService.loadUserByUsername(username);
			
			if(jwtUtil.validateToken(jwt, userDetails.getUsername())) {
				UsernamePasswordAuthenticationToken token=
						new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
				
				token.setDetails(new WebAuthenticationDetailsSource().buildDetails(reqest));
				SecurityContextHolder.getContext().setAuthentication(token);
			}
		}
		filterChain.doFilter(reqest, response);
	}
	
	
}
