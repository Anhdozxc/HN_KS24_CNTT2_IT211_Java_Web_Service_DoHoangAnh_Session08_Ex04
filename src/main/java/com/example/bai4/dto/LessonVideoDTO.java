package com.example.bai4.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO để trả về thông tin video bài giảng cho Frontend
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LessonVideoDTO {
    private Long id;
    private Long courseId;
    private String title;
    private String videoUrl;
    private Boolean isFree;
}

