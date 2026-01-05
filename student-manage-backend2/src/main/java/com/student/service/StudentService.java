package com.student.service;

import com.student.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> listStudentWithMajor();
    boolean addStudent(Student student);
    boolean updateStudent(Student student);
    boolean deleteStudent(String stuId);
    Student getStudentById(String stuId);
}
