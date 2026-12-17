package com.ravi.exception;

import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;


import org.springframework.security.core.AuthenticationException;
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ValidationExceptionResponse> handleMethodArgumentNotValid(
	                                              MethodArgumentNotValidException ex,
	                                              HttpServletRequest request) {

	    
		Map<String, List<String>> errors = new LinkedHashMap<>();

		    ex.getBindingResult().getFieldErrors().forEach(error -> {

		        String message = Objects.requireNonNullElse(
		                error.getDefaultMessage(),
		                "Invalid value"
		        );

		        List<String> fieldErrors = errors.computeIfAbsent(
		                error.getField(),
		                key -> new ArrayList<>()
		        );

		        boolean requiredErrorExists = fieldErrors.stream()
		                .anyMatch(existing -> existing.toLowerCase().contains("required"));

		        boolean currentErrorIsRequired = message.toLowerCase().contains("required");

		        if (currentErrorIsRequired) {
		            fieldErrors.clear();
		            fieldErrors.add(message);
		        } else if (!requiredErrorExists) {
		            fieldErrors.add(message);
		        }
		    });

		    
		    log.error(
				    "Validation failed.",
				    request.getRequestURI(),
				    ex
				);
		    
		    ValidationExceptionResponse response = new ValidationExceptionResponse(
		            "ERROR",
		            "Validation failed",
		            HttpStatus.BAD_REQUEST.value(),
		            request.getRequestURI(),
		            Instant.now(),
		            errors
		    );
	    return ResponseEntity.badRequest().body(response);
	}
	
	//Authentication handler
	@ExceptionHandler(AuthenticationException.class)
	public ResponseEntity<ExceptionResponse> handleAuthenticationException(
	        AuthenticationException ex,
	        HttpServletRequest request) {

	    log.warn(
	        "Authentication failed for request: {}",
	        request.getRequestURI()
	    );

	    ExceptionResponse response = new ExceptionResponse(
	            "ERROR",
	            "Invalid email or password",
	            HttpStatus.UNAUTHORIZED.value(),
	            request.getRequestURI(),
	            Instant.now()
	    );

	    return ResponseEntity
	            .status(HttpStatus.UNAUTHORIZED)
	            .body(response);
	}
	
	// To handle Malformed JSON syntax and Incorrect JSON data types.
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ExceptionResponse> handleHttpMessageNotReadable(
	        HttpMessageNotReadableException ex,
	        HttpServletRequest request) {

	    ExceptionResponse response = new ExceptionResponse(
	            "ERROR",
	            "Invalid request body or JSON format",
	            HttpStatus.BAD_REQUEST.value(),
	            request.getRequestURI(),
	            Instant.now()
	    );

	    return ResponseEntity.badRequest().body(response);
	}//method
	
	
	//Database exceptions
	@ExceptionHandler(DataAccessResourceFailureException.class)
	public ResponseEntity<ExceptionResponse> handleDatabaseUnavailable(
	        DataAccessResourceFailureException ex,
	        HttpServletRequest request) {
		
		
		log.error(
			    "Database service is currently unavailable. Please try again later.",
			    request.getRequestURI(),
			    ex
			);

	    ExceptionResponse response = new ExceptionResponse(
	            "ERROR",
	            "Database service is currently unavailable. Please try again later.",
	            HttpStatus.SERVICE_UNAVAILABLE.value(),
	            request.getRequestURI(),
	            Instant.now()
	    );

	    return ResponseEntity
	            .status(HttpStatus.SERVICE_UNAVAILABLE)
	            .body(response);
	}//method
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ExceptionResponse> handleDataIntegrityViolation(
	        DataIntegrityViolationException ex,
	        HttpServletRequest request) {
		
		log.error(
			    "The request conflicts with existing data.",
			    request.getRequestURI(),
			    ex
			);

	    ExceptionResponse response = new ExceptionResponse(
	            "ERROR",
	            "The request conflicts with existing data.",
	            HttpStatus.CONFLICT.value(),
	            request.getRequestURI(),
	            Instant.now()
	    );

	    return ResponseEntity
	            .status(HttpStatus.CONFLICT)
	            .body(response);
	}//method
	
	@ExceptionHandler(DataAccessException.class)
	public ResponseEntity<ExceptionResponse> handleDataAccessException(
	        DataAccessException ex,
	        HttpServletRequest request) {
		
		log.error(
			    "Unable to process your request due to a database error.",
			    request.getRequestURI(),
			    ex
			);

	    ExceptionResponse response = new ExceptionResponse(
	            "ERROR",
	            "Unable to process your request due to a database error.",
	            HttpStatus.INTERNAL_SERVER_ERROR.value(),
	            request.getRequestURI(),
	            Instant.now()
	    );

	    return ResponseEntity
	            .status(HttpStatus.INTERNAL_SERVER_ERROR)
	            .body(response);
	}//method
	
	
	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ExceptionResponse> handleEmailAlreadyExists(
			                              EmailAlreadyExistsException ex, HttpServletRequest request){
		
		log.error(
			    "An account with this email address already exists. Request {} ",
			    request.getRequestURI(),
			    ex
			);
		
		//Prepare the response
		ExceptionResponse response=new ExceptionResponse(
				"ERROR",
				"An account with this email address already exists.",
				HttpStatus.CONFLICT.value(),
				request.getRequestURI(),
				Instant.now()				
				);
		
		return ResponseEntity
				.status(HttpStatus.CONFLICT)
				.body(response);
		
	}//method
		
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ExceptionResponse> handleGlobalException(
	        Exception ex,
	        HttpServletRequest request) {
		
		log.error(
			    "Unexpected exception occurred while processing request: {}",
			    request.getRequestURI(),
			    ex
			);

	    ExceptionResponse response = new ExceptionResponse(
	            "ERROR",
	            "An unexpected error occurred. Please try again later.",
	            HttpStatus.INTERNAL_SERVER_ERROR.value(),
	            request.getRequestURI(),
	            Instant.now()
	    );

	    return ResponseEntity
	            .status(HttpStatus.INTERNAL_SERVER_ERROR)
	            .body(response);
	}//method
	
	
	
}//class
