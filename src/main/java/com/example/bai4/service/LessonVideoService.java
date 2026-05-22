package com.example.bai4.service;

import com.example.bai4.dto.LessonVideoDTO;
import com.example.bai4.entity.LessonVideo;
import com.example.bai4.exception.AccessDeniedException;
import com.example.bai4.exception.ResourceNotFoundException;
import com.example.bai4.repository.LessonVideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Service Layer - Xử lý logic nghiệp vụ
 * Không chứa try-catch, các ngoại lệ được ném ra tự nhiên để AOP và @RestControllerAdvice xử lý
 */
@Service
public class LessonVideoService {

    @Autowired
    private LessonVideoRepository lessonVideoRepository;

    /**
     * Phương thức lấy link video để xem
     *
     * Kiểm tra 2 điều kiện:
     * 1. Video có tồn tại trong hệ thống không?
     * 2. Nếu video không miễn phí, người dùng đã mua khóa học chứa video này chưa?
     *
     * @param lessonId - ID của video bài giảng
     * @param userId - ID của người dùng từ header X-User
     * @return DTO chứa thông tin video
     * @throws ResourceNotFoundException nếu video không tồn tại
     * @throws AccessDeniedException nếu người dùng chưa mua khóa học
     */
    public LessonVideoDTO watchLesson(Long lessonId, String userId) {
        // Kiểm tra video có tồn tại không
        LessonVideo lesson = lessonVideoRepository.findById(lessonId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Video bài giảng với ID " + lessonId + " không tồn tại trong hệ thống"
            ));

        // Kiểm tra nếu video không miễn phí, người dùng phải mua khóa học
        if (!lesson.getIsFree()) {
            // Kiểm tra quyền truy cập - giả định: userId = "user" thì có quyền, ngược lại không có
            // Trong thực tế, sẽ kiểm tra database bảng Purchase/Enrollment
            if (!hasAccessToCourse(userId, lesson.getCourseId())) {
                throw new AccessDeniedException(
                    "Bạn chưa mua khóa học này. Vui lòng mua khóa học để xem video bài giảng"
                );
            }
        }

        // Convert entity sang DTO và trả về
        return new LessonVideoDTO(
            lesson.getId(),
            lesson.getCourseId(),
            lesson.getTitle(),
            lesson.getVideoUrl(),
            lesson.getIsFree()
        );
    }

    /**
     * Kiểm tra xem người dùng có quyền truy cập vào khóa học hay không
     * Đây là logic giả định - trong thực tế sẽ kiểm tra bảng Purchase/Enrollment
     *
     * @param userId - ID của người dùng
     * @param courseId - ID của khóa học
     * @return true nếu người dùng có quyền, false nếu không
     */
    private boolean hasAccessToCourse(String userId, Long courseId) {
        // Giả định: nếu userId là "user" hoặc "admin" thì có quyền
        // Trong thực tế sẽ query database để kiểm tra
        return userId != null &&
               (userId.equals("user") || userId.equals("admin") || userId.startsWith("user"));
    }
}

