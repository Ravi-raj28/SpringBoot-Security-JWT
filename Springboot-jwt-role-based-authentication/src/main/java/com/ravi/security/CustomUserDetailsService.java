package com.ravi.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ravi.entity.UserEntity;
import com.ravi.repository.IUserRepository;

import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService{
	
	private final  IUserRepository userRepository;

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		
		UserEntity user = userRepository.findByEmailWithRoles(email).orElseThrow( ()-> new UsernameNotFoundException("Invalid Email or password"));
		
		return new CustomUserDetails(user);
	}//method
	
	

}//class
