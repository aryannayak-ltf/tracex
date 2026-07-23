package com.audit.auditframework.audit;


import lombok.Data;

@Data
public class AuditRequest {

    private String username;

    private String apiName;

    private String httpMethod;

    private String requestBody;

}