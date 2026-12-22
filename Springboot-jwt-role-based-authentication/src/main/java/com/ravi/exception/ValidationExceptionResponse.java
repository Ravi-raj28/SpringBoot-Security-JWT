package com.ravi.exception;

import java.time.Instant;
import java.util.List;
import java.util.Map;

public record ValidationExceptionResponse(String response,
        String resultText,
        int status,
        String path,
        Instant timestamp,
        Map<String, List<String>> errors) 
{}//record
