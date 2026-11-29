package com.ravi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.ravi.entity.UserEntity;

public interface IUserRepository extends JpaRepository<UserEntity, Long> {

	public Optional<UserEntity> findByEmail(String email);
	
	public boolean existsByEmail(String email);
	
	@Query("""
		    SELECT DISTINCT u
		    FROM UserEntity u
		    LEFT JOIN FETCH u.userRoles ur
		    LEFT JOIN FETCH ur.role
		    WHERE u.email = :email
		    """)
		Optional<UserEntity> findByEmailWithRoles(@Param("email") String email);
	
}//interface
