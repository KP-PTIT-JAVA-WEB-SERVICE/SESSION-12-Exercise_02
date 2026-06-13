package com.ptit.exercise_02.service.impl;

import com.ptit.exercise_02.model.Course;
import com.ptit.exercise_02.service.CourseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    private final Logger logger = LoggerFactory.getLogger(CourseServiceImpl.class);
    private final List<Course> courses = new ArrayList<>();
    private Long currentId = 1L;

    @Override
    public List<Course> findAll() {
        return courses;
    }

    @Override
    public Course findById(Long id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }
        logger.warn("Không tìm thấy Course với ID: {}", id);
        return null;
    }

    @Override
    public Course save(Course course) {
        course.setId(currentId++);
        courses.add(course);
        logger.info("Tạo mới khóa học thành công: {} (ID: {})", course.getCourseName(), course.getId());
        return course;
    }

    @Override
    public Course update(Long id, Course updatedCourse) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId().equals(id)) {
                updatedCourse.setId(id);
                courses.set(i, updatedCourse);
                logger.info("Cập nhật khóa học thành công: {} (ID: {})", updatedCourse.getCourseName(), id);
                return updatedCourse;
            }
        }
        logger.warn("Cập nhật thất bại. Không tìm thấy Course với ID: {}", id);
        return null;
    }

    @Override
    public boolean delete(Long id) {
        boolean removed = courses.removeIf(course -> course.getId().equals(id));
        if (!removed) {
            logger.warn("Xóa thất bại. Không tìm thấy Course với ID: {}", id);
        }
        return removed;
    }
}