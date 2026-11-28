package com.ravi.service.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ravi.dto.request.UserRegistrationRequest;
import com.ravi.dto.response.ApiResponse;
import com.ravi.entity.RoleEntity;
import com.ravi.entity.UserEntity;
import com.ravi.entity.UserRoleEntity;
import com.ravi.enums.RoleName;
import com.ravi.repository.IRoleRepository;
import com.ravi.repository.IUserRepository;
import com.ravi.repository.IUserRoleRepository;
import com.ravi.service.IUserService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
@Transactional
public class UserServiceImpl implements IUserService {

	
	private final IUserRepository userRepository;
	
	private final IRoleRepository roleRepository;
	
	private final IUserRoleRepository userRoleRepository;
	
	private final PasswordEncoder pwdEncoder;
	
	@Override
	public ApiResponse registerUser(UserRegistrationRequest request) {
		
		
		
				
		//Check whether the email is already exists
		if(userRepository.existsByEmail(request.email())) {
			
			throw new RuntimeException("Email already registered");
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

}//class
