package com.ravi.security;

import java.util.Collection;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.ravi.entity.UserEntity;
import com.ravi.entity.UserRoleEntity;
import com.ravi.enums.AccountStatus;


public class CustomUserDetails implements UserDetails{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private final UserEntity user;
	
	public CustomUserDetails(UserEntity user){
		
		this.user=user;
		
	}//constructor

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		
		return user.getUserRoles().stream()
		                                .filter(UserRoleEntity::isActive)
		                                .map(userRole-> new SimpleGrantedAuthority(
		                                		userRole.getRole().getRoleName().name()
		                                		))
		                                .collect(Collectors.toSet());
		
		
	}//method

	@Override
	public @Nullable String getPassword() {
		
		return user.getPassword();
	}//method

	@Override
	public String getUsername() {
		
		return user.getEmail();
	}//method
	
	
	@Override
	public boolean isAccountNonExpired() {
	    return true;
	}

	@Override
	public boolean isAccountNonLocked() {
	    return user.getAccountStatus() != AccountStatus.LOCKED;
	}

	@Override
	public boolean isCredentialsNonExpired() {
	    return true;
	}

	@Override
	public boolean isEnabled() {
	    return user.getAccountStatus() == AccountStatus.ACTIVE;
	}

}//class
