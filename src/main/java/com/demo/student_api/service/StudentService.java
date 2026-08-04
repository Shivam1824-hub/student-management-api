package com.demo.student_api.service;

import com.demo.student_api.exception.StudentNotFoundException;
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

    public Student getStudentsById(int id) {
        return repository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student with id " + id + " not found"));
    }

    public Student getStudentsByName(String name) {
        return repository.findAllByName(name);
    }

    public Student addStudents(Student student) {
        return repository.save(student);
    }

    public Student updateStudents(int id, Student updatedStudent) {
        Student student = repository.findById(id).orElse(null);
        if (student == null)
            return null;
        student.setName(updatedStudent.getName());
        return repository.save(student);

    }

    public String deleteStudents(int id) {
        Student student = repository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student with id " + id + " not found"));
        repository.deleteById(student);
        return "Student deleted successfully";
    }

    public boolean searchStudents(String name) {
        return repository.existsByName(name);
    }
}

