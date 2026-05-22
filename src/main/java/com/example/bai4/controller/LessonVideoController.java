package com.example.bai4.controller;

import com.example.bai4.dto.LessonVideoDTO;
import com.example.bai4.service.LessonVideoService;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * REST Controller để xử lý các API về video bài giảng
 * Sử dụng @Validated để bật validation trên @RequestParam
 */
@RestController
@RequestMapping("/api/lessons")
@Validated
public class LessonVideoController {

    @Autowired
    private LessonVideoService lessonVideoService;

    /**
     * API lấy link video bài giảng để xem
     *
     * Endpoint: GET /api/lessons/watch?lessonId=105
     * Header: X-User (ID của người dùng)
     *
     * @param lessonId - ID của video bài giảng (phải >= 1)
     * @param userId - ID của người dùng từ header X-User
     * @return ResponseEntity chứa LessonVideoDTO hoặc lỗi (được xử lý bởi GlobalExceptionHandler)
     */
    @GetMapping("/watch")
    public ResponseEntity<LessonVideoDTO> watchLesson(
            @RequestParam @Min(value = 1, message = "lessonId phải lớn hơn 0") Long lessonId,
            @RequestHeader(value = "X-User", required = false) String userId
    ) {
        // Gọi service để kiểm tra và lấy thông tin video
        LessonVideoDTO video = lessonVideoService.watchLesson(lessonId, userId);

        // Trả về HTTP 200 OK cùng với DTO
        return ResponseEntity.ok(video);
    }
}

