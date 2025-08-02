package com.example.SpringSecurity.service;

import com.example.SpringSecurity.view.Student;

import java.util.List;

public interface SecurityService {
    List<Student> getStudentList();

    void updateStudent(Student studentList);
}
