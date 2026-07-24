package com.demo.student_api.repository;

import com.demo.student_api.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    private final List<Student> students = new ArrayList<>();

    public StudentRepository() {

        students.add(new Student(1, "Sham"));
        students.add(new Student(2, "Rahul"));
        students.add(new Student(3, "raj"));
    }

    public List<Student> getStudents() {// show all students ??
        return students;
        //return studentService.getStudents();
    }

    public Student getStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public Student getStudentByName(String name) {
        for (Student student : students) {
            if (student.getName().equals(name)) {
                return student;
            }
        }
        return null;
    }

    public Student addStudent(Student student) {
        students.add(student);
        return student;
    }

    public Student updateStudent(int id, Student updatedStudent) {
        for (Student student : students) {
            if (student.getId() == id) {
                student.setName(updatedStudent.getName());// why student ??
                return student;
            }
        }
        return null;
    }

    public String deleteStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                students.remove(student);// why here students not student but in abvoe it student not students ?? isn't students is
                // new arry where it loop thru and remove new array not acutal array
                return "Student deleted successfully";
            }
        }
        return "Student not found";
    }

    public Student searchStudent(String name) {
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                return student;
            }
        }
        return null;

    }


}
