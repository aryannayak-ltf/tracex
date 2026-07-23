package com.audit.auditframework.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;
import org.slf4j.MDC;

@Component
public class CorrelationIdFilter extends OncePerRequestFilter {

    public static final String CORRELATION_ID = "Correlation-Id";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // Generate Correlation ID
        String correlationId = UUID.randomUUID().toString();

        String traceId =
        UUID.randomUUID().toString();

        MDC.put("correlationId", correlationId);
        MDC.put("traceId", traceId);

        // Store in request
        request.setAttribute(CORRELATION_ID, correlationId);

        // Return in response header
        response.setHeader(CORRELATION_ID, correlationId);
        request.setAttribute(
        "Trace-Id",
        traceId
       );

        System.out.println("======================================");
        System.out.println("Correlation ID : " + correlationId);
        System.out.println("Request URI    : " + request.getRequestURI());
        System.out.println("HTTP Method    : " + request.getMethod());
        System.out.println("======================================");

        try {

       filterChain.doFilter(request, response);

      } finally {

    MDC.clear();

    }
    }
}