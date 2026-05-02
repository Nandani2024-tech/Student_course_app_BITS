package com.project.studentcourseapp.controller;

import com.project.studentcourseapp.entity.Course;
import com.project.studentcourseapp.entity.Student;
import com.project.studentcourseapp.repository.CourseRepository;
import com.project.studentcourseapp.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @Autowired
    private CourseRepository courseRepo;   // ✅ THIS WAS MISSING

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("students", service.getAllStudents());
        model.addAttribute("courses", courseRepo.findAll());
        return "index";
    }

    @PostMapping("/save")
    public String save(@RequestParam String name,
                       @RequestParam Long courseId) {

        Course course = courseRepo.findById(courseId).orElseThrow();

        Student student = new Student();
        student.setName(name);
        student.setCourses(List.of(course));

        service.saveStudent(student);

        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = service.getAllStudents()
                .stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow();

        model.addAttribute("student", student);
        return "edit";
    }

    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id,
                                @ModelAttribute Student student) {
        service.updateStudent(id, student);
        return "redirect:/";
    }
    @GetMapping("/search")
    public String search(@RequestParam String title, Model model) {
        model.addAttribute("students", service.findStudentsByCourseTitle(title));
        model.addAttribute("courses", courseRepo.findAll());
        return "index";
    }
}