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
        return repository.findAll();
    }

    public Student getStudentById(int id) {
        return repository.findById(id).orElse(null);
    }

    public Student getStudentByName(String name) {
        return repository.findByName(name);
    }


    public Student addStudent(Student student) {
        return repository.save(student);
    }

    public Student updateStudent(int id, Student updatedStudent) {
        Student student = repository.findById(id).orElse(null);
        if (student == null)
            return null;
        student.setName(updatedStudent.getName());
        return repository.save(student);

    }


    public String deleteStudent(int id) {
        repository.deleteById(id);
        return "Student deleted successfully";
    }


    public boolean searchStudent(String name) {
        return repository.existsByName(name);
    }
}

