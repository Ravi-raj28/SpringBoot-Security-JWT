package com.ravi.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ravi.security.filter.HttpRequestLoggingFilter;
import com.ravi.security.filter.JwtAuthenticationFilter;
import com.ravi.security.handler.CustomAccessDeniedHandler;
import com.ravi.security.handler.CustomAuthenticationEntryPoint;

import lombok.AllArgsConstructor;

@Configuration
@AllArgsConstructor
public class SecurityConfig {
	
	private final HttpRequestLoggingFilter httpRequestLoggingFilter;
	private final CustomAuthenticationEntryPoint customAuthenticationEntryPoint;
	private final CustomAccessDeniedHandler customAccessDeniedHandler;
	private final JwtAuthenticationFilter jwtAuthenticationFilter;

	@Bean
	PasswordEncoder pwdEncoder() {
		
		return new BCryptPasswordEncoder();
	}//method
	
	@Bean
	AuthenticationManager authManager(
			    AuthenticationConfiguration config) throws Exception{
		
		return config.getAuthenticationManager();
		
	}//method
	
	
	//Prevent duplicate filter registration
	@Bean
	FilterRegistrationBean<JwtAuthenticationFilter> jwtFilterRegistration(
	        JwtAuthenticationFilter filter) {

	    FilterRegistrationBean<JwtAuthenticationFilter> registration =
	            new FilterRegistrationBean<>(filter);

	    registration.setEnabled(false);

	    return registration;
	}//method
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		
		http
		.exceptionHandling(exception -> exception
			    .authenticationEntryPoint(customAuthenticationEntryPoint)
			    .accessDeniedHandler(customAccessDeniedHandler)
			    
			   )
		  .csrf(AbstractHttpConfigurer::disable)
		  
		  .addFilterBefore(
				    jwtAuthenticationFilter,
				    UsernamePasswordAuthenticationFilter.class
				)
		  .addFilterBefore(httpRequestLoggingFilter, 
                  JwtAuthenticationFilter.class)
		  .authorizeHttpRequests(auth-> auth
				  .requestMatchers(
                         HttpMethod.POST,
                         "/api/user/register",
                         "/api/auth/login"
						  ).permitAll()
				  .requestMatchers("/api/user/**").hasAuthority("ROLE_USER")
				  .requestMatchers("/api/admin/**").hasAuthority("ROLE_ADMIN") // 
				  .anyRequest().authenticated())
		  //Spring Security won't create or use an HTTP session to maintain authentication.
		  .sessionManagement(session->session
				  .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
				  
				  
				 );
		
		
		
		return http.build();
		
	}//method
	
}//class
