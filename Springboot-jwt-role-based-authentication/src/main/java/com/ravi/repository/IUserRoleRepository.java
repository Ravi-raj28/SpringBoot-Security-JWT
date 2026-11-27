package com.ravi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ravi.entity.UserRoleEntity;

public interface IUserRoleRepository extends JpaRepository<UserRoleEntity, Long> {

}//interface
