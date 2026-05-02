package com.project.studentcourseapp.repository;

import com.project.studentcourseapp.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {

}
