package com.demo.student_api.repository;

import com.demo.student_api.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    Student findAllByName(String name);

    boolean existsByName(String name);

    void deleteById(Student student);
}
