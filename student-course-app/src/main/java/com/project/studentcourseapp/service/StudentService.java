package com.project.studentcourseapp.service;

import com.project.studentcourseapp.entity.Course;
import com.project.studentcourseapp.entity.Student;
import com.project.studentcourseapp.repository.CourseRepository;
import com.project.studentcourseapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    @Autowired
    private CourseRepository courseRepo;

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }
    public Student updateStudent(Long id, Student updatedStudent) {
        Student student = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setName(updatedStudent.getName());
        return repo.save(student);
    }
    public List<Student> findStudentsByCourseTitle(String title) {
        return repo.findStudentsByCourseTitle(title);
    }
}