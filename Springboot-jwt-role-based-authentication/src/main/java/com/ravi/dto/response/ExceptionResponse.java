package com.ravi.dto.response;

import java.time.Instant;

public record ExceptionResponse(
		        String response,
		        String resultText,
		        int status,
		        String path,
		        Instant timestamp
		) {} //record
