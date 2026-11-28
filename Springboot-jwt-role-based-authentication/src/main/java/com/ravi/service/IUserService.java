package com.ravi.service;

import com.ravi.dto.request.UserRegistrationRequest;
import com.ravi.dto.response.ApiResponse;

public interface IUserService {

	//Registration 
	public ApiResponse registerUser(UserRegistrationRequest request);
	
   // user profile, account management
	
}//Interface
