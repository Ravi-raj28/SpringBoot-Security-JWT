package com.ravi.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.ravi.enums.AccountStatus;
import com.ravi.enums.Gender;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="USER_INFO")
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="USER_ID")
	private Long userId;
	
	@Column(name="FULL_NAME", nullable=false)
	private String fullName;
	
	@Column(name="EMAIL_ID",nullable=false, unique = true)
	private String email;
	
	@Column(name="PASSWORD", nullable=false)
	private String password;
	
	@Column(name="GENDER",nullable=false)
	@Enumerated(EnumType.STRING)
	private Gender gender;
	
	@Column(name="ACCOUNT_STATUS", nullable=false)
	@Enumerated(EnumType.STRING)
	private AccountStatus accountStatus=AccountStatus.LOCKED;
	
	@Column(name="FAILED_LOGIN_ATTEMPTS", nullable=false)
	private Integer failedLoginAttempts=0;
	
	@Column(name="LAST_LOGIN")
	private LocalDateTime lastLogin;
	
	@Column(name="CONTACT_NUMBER", nullable=false)
	private Long contactNumber;
	
	@Column(name="DOB", nullable=false)
	private LocalDate dob;
	
	@Column(name="CREATED_ON", updatable = false)
	@CreationTimestamp
	private LocalDateTime createdOn;
	
	@Column(name="CREATED_BY")
	private String createdBy;
	
	@UpdateTimestamp
	@Column(name="UPDATED_ON")
	private LocalDateTime updatedOn;

	@Column(name="UPDATED_BY")
	private String updatedBy;

	@OneToMany(mappedBy="user",fetch=FetchType.LAZY)
	private Set<UserRoleEntity> userRoles= new HashSet<>();
	
		
}//class
