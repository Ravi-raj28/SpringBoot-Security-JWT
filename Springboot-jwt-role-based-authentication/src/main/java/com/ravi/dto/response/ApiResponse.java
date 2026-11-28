package com.ravi.dto.response;

import java.time.Instant;

import org.springframework.http.HttpStatus;

  public record ApiResponse(
		  
		  String response,
		  String resultText,
		  Integer status,
	      Instant timestamp) 
   {
	  
	  public static ApiResponse success(HttpStatus status, String resultText) {
		  return new ApiResponse(
				  status.name(),
				  resultText,
				  status.value(),
				  Instant.now()
				  );
	  }

	  
   }//record
