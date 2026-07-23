package com.audit.auditframework.util;

import jakarta.servlet.http.HttpServletRequest;

public class TraceIdUtil {

    private TraceIdUtil() {
    }

    public static String getTraceId(
            HttpServletRequest request
    ) {

        Object value =
                request.getAttribute("Trace-Id");

        if (value != null) {

            return value.toString();
        }

        return null;
    }
}