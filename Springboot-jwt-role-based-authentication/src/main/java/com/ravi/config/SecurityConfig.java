package com.ravi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	PasswordEncoder pwdEncoder() {
		
		return new BCryptPasswordEncoder();
	}//method
	
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
		
		http
		  .csrf(AbstractHttpConfigurer::disable)
		  
		  .authorizeHttpRequests(auth-> auth
				  .requestMatchers(
                         HttpMethod.POST,
                         "/api/auth/register",
                         "/api/auth/login"
						  ).permitAll()
				  .anyRequest().authenticated())
		  //Spring Security won't create or use an HTTP session to maintain authentication.
		  .sessionManagement(session->session
				  .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
				  	 		  
		  );
		
		
		
		return http.build();
		
	}//method
	
}//class
