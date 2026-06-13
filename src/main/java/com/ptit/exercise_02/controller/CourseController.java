package com.ptit.exercise_02.controller;

import com.ptit.exercise_02.model.Course;
import com.ptit.exercise_02.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final Logger logger = LoggerFactory.getLogger(CourseController.class);
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        logger.info("GET /api/courses - Yêu cầu lấy tất cả khóa học");
        return ResponseEntity.ok(courseService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        logger.info("GET /api/courses/{} - Yêu cầu lấy khóa học theo ID", id);
        Course course = courseService.findById(id);
        if (course == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(course);
    }

    @PostMapping
    public ResponseEntity<?> createCourse(@RequestBody Course course) {
        logger.info("POST /api/courses - Yêu cầu tạo mới khóa học");
        try {
            // Giả lập một lỗi RuntimeException nếu fee âm để test log ERROR
            if (course.getFee() != null && course.getFee() < 0) {
                throw new RuntimeException("Học phí không thể là số âm!");
            }
            Course savedCourse = courseService.save(course);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedCourse);
        } catch (RuntimeException e) {
            logger.error("Đã xảy ra lỗi RuntimeException khi tạo khóa học: {}", e.getMessage(), e);
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course course) {
        logger.info("PUT /api/courses/{} - Yêu cầu cập nhật khóa học", id);
        Course updatedCourse = courseService.update(id, course);
        if (updatedCourse == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedCourse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        logger.info("DELETE /api/courses/{} - Yêu cầu xóa khóa học", id);
        boolean isDeleted = courseService.delete(id);
        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}