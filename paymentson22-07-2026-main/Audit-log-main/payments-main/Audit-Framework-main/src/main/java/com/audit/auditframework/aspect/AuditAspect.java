package com.audit.auditframework.aspect;


import com.audit.auditframework.annotation.Auditable;
import com.audit.auditframework.entity.AuditLog;
import com.audit.auditframework.repository.AuditRepository;
import com.audit.auditframework.util.CorrelationIdUtil;
import com.audit.auditframework.util.TraceIdUtil;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Component;


import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;


import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;



@Aspect
@Component
public class AuditAspect {


    @Autowired
    private AuditRepository auditRepository;


    private final ObjectMapper objectMapper =
            new ObjectMapper();



    @Around(
            "execution(* com.audit.auditframework.controller..*(..)) " +
            "&& !execution(* com.audit.auditframework.controller.AuditController.*(..))"
    )
    public Object auditApi(
            ProceedingJoinPoint joinPoint
    ) throws Throwable {



        long startTime =
                System.currentTimeMillis();



        Object result = null;


        String status =
                "SUCCESS";


        String exceptionMessage =
                null;



        AuditLog auditLog =
                new AuditLog();



        try {


            result =
                    joinPoint.proceed();


        }
        catch(Exception ex){


            status =
                    "FAILED";


            exceptionMessage =
                    ex.getMessage();


            throw ex;

        }


        finally {


            auditLog.setStatus(status);


            auditLog.setExceptionMessage(
                    exceptionMessage
            );


            auditLog.setExecutionTime(
                    System.currentTimeMillis()
                    -
                    startTime
            );


            auditLog.setTimestamp(
                    LocalDateTime.now()
            );



            auditLog.setApiName(
                    joinPoint.getSignature()
                            .getName()
            );




            /*
             * Annotation details
             */


            MethodSignature signature =
                    (MethodSignature)
                            joinPoint.getSignature();


            Method method =
                    signature.getMethod();


            Auditable auditable =
                    method.getAnnotation(
                            Auditable.class
                    );



            if(auditable != null){


                auditLog.setModule(
                        auditable.module()
                );


                auditLog.setAction(
                        auditable.action()
                );

            }





            ServletRequestAttributes attributes =
                    (ServletRequestAttributes)
                            RequestContextHolder
                                    .getRequestAttributes();



            if(attributes != null){


                HttpServletRequest request =
                        attributes.getRequest();


                HttpServletResponse response =
                        attributes.getResponse();




                /*
                 * User information
                 */


                Authentication authentication =
                        SecurityContextHolder
                                .getContext()
                                .getAuthentication();



                if(authentication != null
                        &&
                        authentication.isAuthenticated()
                        &&
                        !"anonymousUser".equals(
                                authentication.getPrincipal()
                        )){


                    auditLog.setUsername(
                            authentication.getName()
                    );

                }
                else {


                    auditLog.setUsername(
                            request.getHeader(
                                    "Username"
                            )
                    );

                }




                auditLog.setCustomerId(
                        request.getHeader(
                                "Customer-Id"
                        )
                );





                /*
                 * API details
                 */


                auditLog.setServiceName(
                        "UPI-SERVICE"
                );


                auditLog.setUri(
                        request.getRequestURI()
                );


                auditLog.setHttpMethod(
                        request.getMethod()
                );


                auditLog.setIpAddress(
                        request.getRemoteAddr()
                );


                auditLog.setUserAgent(
                        request.getHeader(
                                "User-Agent"
                        )
                );





                /*
                 * Correlation and Trace ID
                 */


                auditLog.setCorrelationId(
                        CorrelationIdUtil
                                .getCorrelationId(request)
                );


                auditLog.setTraceId(
                        TraceIdUtil
                                .getTraceId(request)
                );





                /*
                 * HTTP Status
                 */


                if(response != null){


                    auditLog.setStatusCode(
                            response.getStatus()
                    );

                }





                /*
                 * Request Body
                 */


                ContentCachingRequestWrapper requestWrapper =
                        (ContentCachingRequestWrapper)
                                request.getAttribute(
                                        "REQUEST_WRAPPER"
                                );



                if(requestWrapper != null){


                    String requestBody =
                            new String(
                                    requestWrapper
                                            .getContentAsByteArray(),
                                    StandardCharsets.UTF_8
                            );



                    if(!requestBody.isBlank()){


                        auditLog.setRequestBody(
                                requestBody
                        );

                    }

                }





                /*
                 * Response Body
                 */


                if(result != null){


                    try {


                        Object responseObject =
                                result;



                        if(result instanceof ResponseEntity<?> entity){


                            responseObject =
                                    entity.getBody();

                        }



                        auditLog.setResponseBody(
                                objectMapper
                                        .writeValueAsString(
                                                responseObject
                                        )
                        );


                    }
                    catch(Exception e){


                        auditLog.setResponseBody(
                                result.toString()
                        );

                    }

                }


                /*
                 * Optional:
                 * Read cached response if needed
                 */


                ContentCachingResponseWrapper responseWrapper =
                        (ContentCachingResponseWrapper)
                                request.getAttribute(
                                        "RESPONSE_WRAPPER"
                                );


                if(responseWrapper != null
                        &&
                        (auditLog.getResponseBody()==null
                        ||
                        auditLog.getResponseBody().isBlank())){


                    String responseBody =
                            new String(
                                    responseWrapper
                                            .getContentAsByteArray(),
                                    StandardCharsets.UTF_8
                            );


                    if(!responseBody.isBlank()){


                        auditLog.setResponseBody(
                                responseBody
                        );

                    }

                }



            }


            auditRepository.save(
                    auditLog
            );


        }



        return result;

    }

}