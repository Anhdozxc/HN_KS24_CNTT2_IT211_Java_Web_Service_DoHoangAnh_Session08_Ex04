package com.example.bai4.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * AOP Aspect - Ghi log các ngoại lệ từ Service Layer
 *
 * Sử dụng @AfterThrowing để "bắt" những method mà ném exception
 * Trích xuất tên Class, tên Method, và chi tiết exception
 * Log ra console trước khi exception được xử lý bởi GlobalExceptionHandler
 */
@Aspect
@Component
public class ExceptionLoggingAspect {

    /**
     * Pointcut để ghi log các exception từ Service layer
     * Áp dụng cho tất cả các method trong package com.example.bai4.service.*Service
     *
     * Khi method ném exception, sẽ ghi log chi tiết trước khi exception đi tới handler
     */
    @AfterThrowing(pointcut = "execution(* com.example.bai4.service.*.*(..)) || execution(* com.example.bai4.service.*.*(..))",
                   throwing = "ex")
    public void logException(JoinPoint joinPoint, Exception ex) {
        // Lấy tên class đang thực thi
        String className = joinPoint.getTarget().getClass().getSimpleName();

        // Lấy tên method đang thực thi
        String methodName = joinPoint.getSignature().getName();

        // Lấy thông điệp exception
        String exceptionMessage = ex.getMessage();

        // Lấy loại exception
        String exceptionType = ex.getClass().getSimpleName();

        // In log chi tiết ra console
        System.err.println("============================================");
        System.err.println("EXCEPTION CAUGHT BY AOP!");
        System.err.println("============================================");
        System.err.println("Class: " + className);
        System.err.println("Method: " + methodName);
        System.err.println("Exception Type: " + exceptionType);
        System.err.println("Message: " + exceptionMessage);
        System.err.println("Timestamp: " + java.time.LocalDateTime.now());
        System.err.println("============================================");
    }
}

