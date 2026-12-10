package com.ravi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ravi.dto.request.LoginRequest;
import com.ravi.dto.request.UserRegistrationRequest;
import com.ravi.dto.response.ApiResponse;
import com.ravi.dto.response.LoginResponse;
import com.ravi.service.IUserService;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {
	
	private final IUserService userService;

	
	
	//User login
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> userLogin(@Valid @RequestBody LoginRequest request){
		
		LoginResponse loginUser = userService.userLogin(request);
		
		
		return ResponseEntity.ok(loginUser);
		
	}//method
	
	
		
}//class
