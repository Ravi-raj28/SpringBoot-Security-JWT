package com.ravi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ravi.dto.request.UserRegistrationRequest;
import com.ravi.dto.response.ApiResponse;
import com.ravi.service.IUserService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;


@RestController
@AllArgsConstructor
@RequestMapping("/api/user")
public class UserController {
	
	
	private final IUserService userService;
	
	//User registration
		@PostMapping("/register")
		public ResponseEntity<ApiResponse> userRegistration(@Valid @RequestBody UserRegistrationRequest request) {
			
			
			System.out.println("User Registration input::"+request);
			
			//Invoke service method
			ApiResponse registerUser = userService.registerUser(request);
			
					
			return ResponseEntity.status(registerUser.status())
					                            .body(registerUser);
			
		}//method
		
		@GetMapping("/dashboard")
		public ResponseEntity<String> userDashboard() {
		    return ResponseEntity.ok("Welcome to User Dashboard");
		}//method
		
		
		
}//class
