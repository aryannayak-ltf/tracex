package com.audit.auditframework.util;


import jakarta.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Component;


@Component
public class RequestContextUtil {


    public String getClientIp(HttpServletRequest request){

        return request.getRemoteAddr();

    }


    public String getUserAgent(HttpServletRequest request){

        return request.getHeader("User-Agent");

    }

}