package com.university.studentmanager.service;

import com.university.studentmanager.model.Student;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class StudentService {
    //  зберігання студентів у пам'яті
    private final List<Student> students = new ArrayList<>();
    private Long nextId = 1L;

    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

    public Optional<Student> getStudentById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst();
    }

    public Student createStudent(Student student) {
        student.setId(nextId++);
        students.add(student);
        return student;
    }


    public Student updateStudent(Long id, Student details) {
        Student student = getStudentById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        student.setFirstName(details.getFirstName());
        student.setLastName(details.getLastName());
        student.setEmail(details.getEmail());
        student.setAge(details.getAge());
        return student;
    }


    public void deleteStudent(Long id) {
        students.removeIf(s -> s.getId().equals(id));
    }
}