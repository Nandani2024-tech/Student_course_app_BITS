package com.project.studentcourseapp;

import com.project.studentcourseapp.entity.Course;
import com.project.studentcourseapp.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class StudentCourseAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentCourseAppApplication.class, args);
    }

    // 👇 ADD THIS METHOD
    @Bean
    CommandLineRunner init(CourseRepository courseRepo) {
        return args -> {
            Course c1 = new Course();
            c1.setTitle("Java");

            Course c2 = new Course();
            c2.setTitle("Spring Boot");

            Course c3 = new Course();
            c3.setTitle("DSA");

            courseRepo.saveAll(List.of(c1, c2, c3));
        };
    }
}