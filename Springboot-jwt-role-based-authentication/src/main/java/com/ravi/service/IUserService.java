package com.ravi.service;

import com.ravi.dto.request.LoginRequest;
import com.ravi.dto.request.UserRegistrationRequest;
import com.ravi.dto.response.ApiResponse;
import com.ravi.dto.response.LoginResponse;

public interface IUserService {

	//Registration 
	public ApiResponse registerUser(UserRegistrationRequest request);
	
	//Login
	public LoginResponse userLogin(LoginRequest request);
	
   // user profile, account management
	
}//Interface
