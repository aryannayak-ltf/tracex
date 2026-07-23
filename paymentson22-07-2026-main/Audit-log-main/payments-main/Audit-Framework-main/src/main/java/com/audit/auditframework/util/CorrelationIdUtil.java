package com.audit.auditframework.util;

import jakarta.servlet.http.HttpServletRequest;


public class CorrelationIdUtil {

    private CorrelationIdUtil() {
    }

    public static String getCorrelationId(HttpServletRequest request) {

        Object value = request.getAttribute("Correlation-Id");

        if (value != null) {
            return value.toString();
        }

        return null;
    }

}