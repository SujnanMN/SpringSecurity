package com.example.SpringSecurity.service;

import com.example.SpringSecurity.dao.SecurityRepo;
import com.example.SpringSecurity.view.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SecurityServiceImpl implements SecurityService{

    SecurityRepo securityRepo;

    public SecurityServiceImpl(SecurityRepo securityRepo) {
        this.securityRepo = securityRepo;
    }

    @Override
    public List<Student> getStudentList() {
        return securityRepo.findAll();
    }

    @Override
    public void updateStudent(Student student) {
        securityRepo.save(student);
    }
}
