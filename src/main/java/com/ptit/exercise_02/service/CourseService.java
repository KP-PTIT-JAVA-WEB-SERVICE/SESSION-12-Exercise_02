package com.ptit.exercise_02.service;

import com.ptit.exercise_02.model.Course;

import java.util.List;

public interface CourseService {
    List<Course> findAll();
    Course findById(Long id);
    Course save(Course course);
    Course update(Long id, Course course);
    boolean delete(Long id);
}