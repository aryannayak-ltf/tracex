package com.audit.auditframework.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuditInterceptor implements HandlerInterceptor {

    private static final String START_TIME = "startTime";

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        request.setAttribute(START_TIME, System.currentTimeMillis());

        System.out.println("========== REQUEST ==========");
        System.out.println("URI        : " + request.getRequestURI());
        System.out.println("Method     : " + request.getMethod());
        System.out.println("=============================");

        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) {

        Long startTime = (Long) request.getAttribute(START_TIME);

        long executionTime = System.currentTimeMillis() - startTime;

        System.out.println("========== RESPONSE ==========");
        System.out.println("Status Code : " + response.getStatus());
        System.out.println("Execution   : " + executionTime + " ms");

        if (ex != null) {
            System.out.println("Exception   : " + ex.getMessage());
        }

        System.out.println("==============================");
    }
}