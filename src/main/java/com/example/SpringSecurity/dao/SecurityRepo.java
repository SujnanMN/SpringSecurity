package com.example.SpringSecurity.dao;

import com.example.SpringSecurity.view.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SecurityRepo extends JpaRepository<Student, Integer> {
}
