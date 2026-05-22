package com.example.bai4.exception;

/**
 * Exception tự định nghĩa - khi tài nguyên (video, khóa học) không tồn tại trong hệ thống
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}

