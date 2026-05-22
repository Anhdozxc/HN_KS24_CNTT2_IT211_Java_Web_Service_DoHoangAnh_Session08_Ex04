package com.example.bai4.exception;

/**
 * Exception tự định nghĩa - khi người dùng không có quyền truy cập tài nguyên
 * Ví dụ: chưa mua khóa học nhưng cố gắng xem video
 */
public class AccessDeniedException extends RuntimeException {

    public AccessDeniedException(String message) {
        super(message);
    }

    public AccessDeniedException(String message, Throwable cause) {
        super(message, cause);
    }
}

