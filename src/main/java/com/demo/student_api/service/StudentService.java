package com.demo.student_api.service;

import com.demo.student_api.model.Student;
import com.demo.student_api.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getStudents() {// show all students ??
        return repository.getStudents();
    }

    public Student getStudentById(int id) {
        return repository.getStudentById(id);
    }

    public Student getStudentByName(String name) {
        return repository.getStudentByName(name);
    }


    public Student addStudent(Student student) {
        return repository.addStudent(student);
    }

    public Student updateStudent(int id, Student updatedStudent) {
        return repository.updateStudent(id, updatedStudent);
    }


    public String deleteStudent(int id) {
        return repository.deleteStudent(id);
    }


    public Student searchStudent(String name) {
        return repository.searchStudent(name);
    }
}

