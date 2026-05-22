package com.example.bai4.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity đại diện cho một video bài giảng trong khóa học
 * Lưu trữ thông tin video, URL, và trạng thái miễn phí/trả phí
 */
@Entity
@Table(name = "lesson_videos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LessonVideo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long courseId;

    @Column(nullable = false)
    private String videoUrl;

    @Column(nullable = false)
    private String title;

    // true = video miễn phí, false = video yêu cầu mua khóa học
    @Column(nullable = false)
    private Boolean isFree;
}

