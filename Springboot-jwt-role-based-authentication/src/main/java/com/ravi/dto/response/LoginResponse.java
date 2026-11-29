package com.ravi.dto.response;

public record LoginResponse(
		String response,
	    String resultText,
	    String accessToken,
	    String tokenType,
	    Long expiresIn		
		) 
{}//record
