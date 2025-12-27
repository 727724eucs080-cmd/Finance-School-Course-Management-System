package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Course;

public interface CourseService {

    Course addCourse(Course course);

    Course getCourseById(Long id);

    List<Course> getAllCourses();

    Course updateCourse(Long id, Course updatedCourse);

    List<Course> getCoursesByInstructor(Long instructorId);

    List<Course> getCoursesByLevel(String level);
    
}

