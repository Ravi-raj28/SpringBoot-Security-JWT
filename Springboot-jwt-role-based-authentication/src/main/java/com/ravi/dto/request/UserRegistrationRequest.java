package com.ravi.dto.request;

import java.time.LocalDate;

import com.ravi.enums.Gender;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRegistrationRequest(
		
		   @NotBlank(message="Full name is required")
		   String fullName,
		   
		   @NotBlank(message="Email is required")
		   
		   @Email(message="Please provide a valid email address")
		    String email,
		    
		    @NotBlank(message="Password is required")
		   @Size(min=7, max=64, message = "Password must contain 7 to 64 characters")
		    String password, 
		    
		    @NotNull(message="Gender is required")
		    Gender gender,
		 
		    @NotNull(message="Date of birth is required")
		    LocalDate dob,
		   
		   @NotNull(message="Contact number is required")
		   Long contactNumber
		) {} //record
