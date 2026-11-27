package com.ravi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ravi.entity.RoleEntity;
import com.ravi.enums.RoleName;

public interface IRoleRepository extends JpaRepository<RoleEntity, Long> {

	public Optional<RoleEntity> findByRoleName(RoleName roleName);
	
}//interface
