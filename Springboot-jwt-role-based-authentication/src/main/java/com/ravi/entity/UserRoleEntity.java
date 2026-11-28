package com.ravi.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
@Entity
@Table(name="USER_ROLES",
uniqueConstraints = {
		@UniqueConstraint(
				columnNames = {"USER_ID","ROLE_ID"}
				)
})
public class UserRoleEntity {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="USER_ROLE_ID")
	private Long userRoleId;
	
	@CreationTimestamp
	@Column(name="ASSIGNED_ON", updatable=false)
	private LocalDateTime assignedOn;
	
	@Column(name="ASSIGNED_BY")
	private String assignedBy;
	
	@Column(name="ROLE_ACTIVE", nullable=false)
	private boolean active=true;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="USER_ID", nullable=false)
	private UserEntity user;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="ROLE_ID", nullable=false)
	private RoleEntity role;
	
	
		
}//Class
