package com.audit.auditframework.util;

import com.audit.auditframework.dto.ApiResponse;

public class ResponseUtil {

    private ResponseUtil() {
    }

    public static ApiResponse success(Object data, String message) {

        return new ApiResponse(true, message, data);

    }

    public static ApiResponse failure(String message) {

        return new ApiResponse(false, message, null);

    }

}