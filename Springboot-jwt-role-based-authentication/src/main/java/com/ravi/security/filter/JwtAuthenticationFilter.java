package com.ravi.security.filter;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ravi.security.CustomUserDetailsService;
import com.ravi.security.jwt.service.JwtService;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter{

	private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;
	
    
    @Override
	protected void doFilterInternal(HttpServletRequest request, 
			                                            HttpServletResponse response, 
			                                            FilterChain filterChain)	throws ServletException, IOException {
		
    	
    	
    	//Read the Authorization header
    	final String authHeader = request.getHeader("Authorization");
    	
    	//Token verification
    	if (authHeader == null || !authHeader.startsWith("Bearer ")) {
    		
    		    		
    	    filterChain.doFilter(request, response);
    	    return;
    	}//if
    	
    	//Extract the JWT token
    	String jwtToken = authHeader.substring(7);
    	
    	try {
    		
       	//Extract username from token
    	String username = jwtService.extractUsername(jwtToken);
    	
    	//Check the existing SecurityContext
    	if (username != null &&
    	        SecurityContextHolder.getContext().getAuthentication() == null) {

    		//Load user details
    	    UserDetails userDetails =
    	            userDetailsService.loadUserByUsername(username);
    	    
    	    // Validate JWT and account status
            if (jwtService.isTokenValid(jwtToken, userDetails)
                    && userDetails.isEnabled()
                    && userDetails.isAccountNonLocked()
                    && userDetails.isAccountNonExpired()
                    && userDetails.isCredentialsNonExpired()) {

                // Create authentication object
                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                userDetails.getAuthorities()
                        );

                // Set authentication
                SecurityContextHolder.getContext()
                        .setAuthentication(authentication);
             
    	    }//if

    	}//if
    	
    }catch(JwtException | IllegalArgumentException | AuthenticationException ex) {
        SecurityContextHolder.clearContext();

    }
    	 filterChain.doFilter(request, response);
		
	}//method

    	
}//class
