package com.ravi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ravi.entity.UserEntity;

public interface IUserRepository extends JpaRepository<UserEntity, Long> {

	public Optional<UserEntity> findByEmail(String email);
	
	public boolean existsByEmail(String email);
	
}//interface
