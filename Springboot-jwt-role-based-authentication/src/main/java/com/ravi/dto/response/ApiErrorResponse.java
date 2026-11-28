package com.ravi.dto.response;

import java.time.Instant;

import org.springframework.http.HttpStatus;

public record ApiErrorResponse( 
		String result,
        Integer code,
        String error,
        String path,
        Instant timestamp
	    ) {
	
	public static ApiErrorResponse failure(HttpStatus status, String error, String path) {
		 
	return new ApiErrorResponse(
			"ERROR",
			status.value(),
			error,
			path,
			Instant.now()	
			
		);
	}
} //record