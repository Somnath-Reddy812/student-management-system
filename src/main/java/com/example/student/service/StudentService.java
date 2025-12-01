package com.example.student.service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import com.example.student.exception.ResourceNotFoundException;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = getStudentById(id);
        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setAge(updatedStudent.getAge());
        return studentRepository.save(existing);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
    // Find by email
public Student getStudentByEmail(String email) {
    return studentRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Student not found with email: " + email));
}

// Find all students above a certain age
public List<Student> getStudentsAboveAge(int age) {
    return studentRepository.findByAgeGreaterThan(age);
}

// Find students by name using custom JPQL
public List<Student> getStudentsByName(String name) {
    return studentRepository.findByNameCustom(name);
}

}