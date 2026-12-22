package com.ravi.service.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ravi.dto.request.LoginRequest;
import com.ravi.dto.request.UserRegistrationRequest;
import com.ravi.dto.response.ApiResponse;
import com.ravi.dto.response.LoginResponse;
import com.ravi.entity.RoleEntity;
import com.ravi.entity.UserEntity;
import com.ravi.entity.UserRoleEntity;
import com.ravi.enums.RoleName;
import com.ravi.exception.EmailAlreadyExistsException;
import com.ravi.repository.IRoleRepository;
import com.ravi.repository.IUserRepository;
import com.ravi.repository.IUserRoleRepository;
import com.ravi.security.jwt.service.JwtService;
import com.ravi.service.IUserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements IUserService {

	
	private final IUserRepository userRepository;
	
	private final IRoleRepository roleRepository;
	
	private final IUserRoleRepository userRoleRepository;
	
	private final PasswordEncoder pwdEncoder;
	
	private final AuthenticationManager authManager;
	
	private final JwtService jwtService;
	
	@Value("${jwt.expiration}")
	private Long expiration;	
	
	@Value("${jwt.token.type}")
	private String tokenType;
	
	@Value("${auth.login.response}")
	private String response;
	
	@Value("${auth.login.message}")
	private String resultText;
	
	@Override
	public ApiResponse registerUser(UserRegistrationRequest request) {
		
		
		//Check whether the email is already exists
		if(userRepository.existsByEmail(request.email())) {
			
			throw new EmailAlreadyExistsException();
		}//if
		
		
		//prepare the encoded password
		String encodedPwd=pwdEncoder.encode(request.password());
		
		//Fetch the roles
		RoleEntity userRole = roleRepository.findByRoleName(RoleName.ROLE_USER).orElseThrow(
				                   ()-> new IllegalArgumentException("Default role ROLE_USER is not configured"));
		
		UserEntity user=new UserEntity();
				
		BeanUtils.copyProperties(request, user);
		
		user.setPassword(encodedPwd);
			
	
		//Save the user details
		UserEntity savedUser = userRepository.save(user);
		
		UserRoleEntity userRoleEntity=new UserRoleEntity();
		
		userRoleEntity.setUser(savedUser);
		userRoleEntity.setRole(userRole);
		userRoleEntity.setAssignedBy("SYSTEM");
		
		
		//Save UserRoleEntity
		userRoleRepository.save(userRoleEntity);
		
		return ApiResponse.success(HttpStatus.CREATED,"User registered successfully");
	}//method
	
	
	@Override
	public LoginResponse userLogin(LoginRequest request) {
		
		Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(
				             request.email(), 
				             request.password()));
		
		//Get the authenticated object
		UserDetails userDetails=(UserDetails)authentication.getPrincipal();
		
		//Generate the token
		String accessToken = jwtService.generateToken(userDetails);
		
		//Get the expiration time
		
		return new LoginResponse(
				"SUCCESS",
				"User Authenticated Successfully",
				accessToken,
				tokenType,
				expiration/1000);
		
	}//method
	
}//class
