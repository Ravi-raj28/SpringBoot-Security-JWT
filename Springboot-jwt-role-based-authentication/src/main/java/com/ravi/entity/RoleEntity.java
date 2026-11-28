package com.ravi.entity;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.ravi.enums.RoleName;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name="ROLES")
public class RoleEntity {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="ROLE_ID")
	private Long roleId;
	
	@Column(name="ROLE_NAME", nullable = false, unique= true)
	@Enumerated(EnumType.STRING)
	private RoleName roleName;
	
	@CreationTimestamp
	@Column(name="CREATED_ON",updatable = false)
	private LocalDateTime createdOn;
	
	@Column(name="CREATED_BY")
	private String createdBy;
	
	@UpdateTimestamp
	@Column(name="UPDATED_ON", insertable=false)
	private LocalDateTime updatedOn;

	@Column(name="UPDATED_BY")
	private String updatedBy;
	
	@OneToMany(mappedBy="role",fetch=FetchType.LAZY)
	private Set<UserRoleEntity> userRoles=new HashSet<>();

}//Class
