package com.example.bai4.config;

import com.example.bai4.entity.Course;
import com.example.bai4.entity.LessonVideo;
import com.example.bai4.repository.LessonVideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Data Initializer - Khởi tạo dữ liệu mẫu vào database khi ứng dụng start
 * Sử dụng CommandLineRunner để chạy code sau khi Spring Boot khởi động xong
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private LessonVideoRepository lessonVideoRepository;

    /**
     * Phương thức run() sẽ được gọi khi ứng dụng khởi động
     * Tạo các dữ liệu mẫu và lưu vào database
     */
    @Override
    public void run(String... args) throws Exception {
        // Xóa dữ liệu cũ nếu có (ngoài dữ liệu được tạo mới)
        lessonVideoRepository.deleteAll();

        // Tạo dữ liệu mẫu

        // Video 1: Video miễn phí (isFree = true)
        LessonVideo video1 = new LessonVideo();
        video1.setCourseId(1L);
        video1.setTitle("Bài 1: Giới thiệu lập trình hướng khía cạnh AOP");
        video1.setVideoUrl("https://www.youtube.com/watch?v=Ona5qGOb5p4");
        video1.setIsFree(true);
        lessonVideoRepository.save(video1);

        // Video 2: Video yêu cầu mua khóa học (isFree = false)
        LessonVideo video2 = new LessonVideo();
        video2.setCourseId(1L);
        video2.setTitle("Bài 2: Advice, JoinPoint, PointCut");
        video2.setVideoUrl("https://www.youtube.com/watch?v=u_vaaUEMrT0");
        video2.setIsFree(false);
        lessonVideoRepository.save(video2);

        // Video 3: Video miễn phí từ khóa học khác
        LessonVideo video3 = new LessonVideo();
        video3.setCourseId(2L);
        video3.setTitle("Bài 1: Giới thiệu việc xử lý ngoại lệ trong Spring");
        video3.setVideoUrl("https://www.youtube.com/watch?v=7bGL-W1RO6Q&t=1s");
        video3.setIsFree(true);
        lessonVideoRepository.save(video3);

        // Video 4: Video trả phí từ khóa học 2
        LessonVideo video4 = new LessonVideo();
        video4.setCourseId(2L);
        video4.setTitle("Bài 2: Hướng dẫn tạo Custom Exception và Annotation");
        video4.setVideoUrl("https://www.youtube.com/watch?v=5dNUxUk_H7k");
        video4.setIsFree(false);
        lessonVideoRepository.save(video4);

        System.out.println("✓ Dữ liệu mẫu đã được khởi tạo thành công!");
        System.out.println("  - Video miễn phí (ID: 1, 3)");
        System.out.println("  - Video trả phí (ID: 2, 4)");
    }
}

