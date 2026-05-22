package com.example.bai4.repository;

import com.example.bai4.entity.LessonVideo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository để truy cập dữ liệu LessonVideo từ database
 * JpaRepository cung cấp các method CRUD mặc định
 */
@Repository
public interface LessonVideoRepository extends JpaRepository<LessonVideo, Long> {
}

