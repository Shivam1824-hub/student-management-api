package com.demo.student_api.controller;

import com.demo.student_api.model.Student;
import com.demo.student_api.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<Student> getStudent() {// show all students ??
        return studentService.getStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return studentService.getStudentsById(id);
    }

    @GetMapping("/name/{name}")
    public Student getStudentByName(@PathVariable String name) {
        return studentService.getStudentsByName(name);
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudents(student);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {
        return studentService.updateStudents(id, updatedStudent);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        return studentService.deleteStudents(id);
    }

    @GetMapping("/search")
    public boolean searchStudent(@RequestParam String name) {
        return studentService.searchStudents(name);
    }
}

