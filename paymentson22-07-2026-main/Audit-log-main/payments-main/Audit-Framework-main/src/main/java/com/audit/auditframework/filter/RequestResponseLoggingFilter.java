package com.audit.auditframework.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.slf4j.MDC;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.util.UUID;


@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class RequestResponseLoggingFilter implements Filter {


    private static final String CORRELATION_ID = "Correlation-Id";

    private static final String TRACE_ID = "Trace-Id";


    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain
    ) throws IOException, ServletException {


        HttpServletRequest httpRequest =
                (HttpServletRequest) request;


        HttpServletResponse httpResponse =
                (HttpServletResponse) response;



        // Get correlation id from incoming request
        String correlationId =
                httpRequest.getHeader(CORRELATION_ID);


        // Generate new correlation id if missing
        if (correlationId == null || correlationId.isEmpty()) {

            correlationId = UUID.randomUUID().toString();

        }


        // Generate trace id for every request
        String traceId =
                UUID.randomUUID().toString();



        // Store IDs in request context

        httpRequest.setAttribute(
                CORRELATION_ID,
                correlationId
        );


        httpRequest.setAttribute(
                TRACE_ID,
                traceId
        );



        // Add IDs to response headers

        httpResponse.setHeader(
                CORRELATION_ID,
                correlationId
        );


        httpResponse.setHeader(
                TRACE_ID,
                traceId
        );



        // Add IDs to MDC for logging

        MDC.put(
                "correlationId",
                correlationId
        );


        MDC.put(
                "traceId",
                traceId
        );



        // Cache request body

        ContentCachingRequestWrapper requestWrapper =
                new ContentCachingRequestWrapper(
                        httpRequest,
                        1024 * 1024
                );



        // Cache response body

        ContentCachingResponseWrapper responseWrapper =
                new ContentCachingResponseWrapper(
                        httpResponse
                );



        /*
         * Store wrappers so AuditAspect can access
         * request and response body
         */

        httpRequest.setAttribute(
                "REQUEST_WRAPPER",
                requestWrapper
        );


        httpRequest.setAttribute(
                "RESPONSE_WRAPPER",
                responseWrapper
        );



        try {


            chain.doFilter(
                    requestWrapper,
                    responseWrapper
            );


        } finally {


            // Send cached response back to client

            responseWrapper.copyBodyToResponse();


            // Clear MDC after request completion

            MDC.clear();

        }

    }

}