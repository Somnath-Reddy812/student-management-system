package com.example.student.controller;


import com.example.student.entity.Student;
import com.example.student.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // CREATE
    @PostMapping
    public Student saveStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // READ all
    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // READ by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
        return studentService.updateStudent(id, student);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }
    // Find by email
@GetMapping("/email/{email}")
public Student getStudentByEmail(@PathVariable String email) {
    return studentService.getStudentByEmail(email);
}

// Find all students above a certain age
@GetMapping("/age/{age}")
public List<Student> getStudentsAboveAge(@PathVariable int age) {
    return studentService.getStudentsAboveAge(age);
}

// Find students by name
@GetMapping("/name/{name}")
public List<Student> getStudentsByName(@PathVariable String name) {
    return studentService.getStudentsByName(name);
}

}