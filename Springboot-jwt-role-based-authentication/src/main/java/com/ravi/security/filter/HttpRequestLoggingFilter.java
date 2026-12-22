package com.ravi.security.filter;

import java.io.IOException;

import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class HttpRequestLoggingFilter extends OncePerRequestFilter {

	@Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {
		
		
        MDC.put("method", request.getMethod());
        MDC.put("requestUri", request.getRequestURI());
        
        log.info("[Request Enter] {} {}",
                request.getMethod(),
                request.getRequestURI());

        try {
            filterChain.doFilter(request, response);

        } finally {

            int status = response.getStatus();

            HttpStatus httpStatus = HttpStatus.resolve(status);

            MDC.put("statusCode", String.valueOf(status));

            MDC.put(
                "statusName",
                httpStatus != null
                    ? httpStatus.name()
                    : "UNKNOWN"
            );
            
            
             String statusMessage = status >= 500 ? "ERROR"
                    : status >= 400 ? "WARN"
                    : "INFO";

            String statusName = httpStatus != null
                    ? httpStatus.name()
                    : "UNKNOWN";

            String logMessage = "[Request Leave] {} {} {} {}";

            if (status >= 500) {
                log.error(logMessage,
                        request.getMethod(),
                        request.getRequestURI(),
                        statusMessage,
                        status,
                        statusName);

            } else if (status >= 400) {
                log.warn(logMessage,
                        request.getMethod(),
                        request.getRequestURI(),
                        statusMessage,
                        status,
                        statusName);

            } else {
                log.info(logMessage,
                        request.getMethod(),
                        request.getRequestURI(),
                        statusMessage,
                        status,
                        statusName);
            }
            
            MDC.remove("method");
            MDC.remove("requestUri");
            MDC.remove("statusCode");
            MDC.remove("statusName");
        }
    }//method

}//class
