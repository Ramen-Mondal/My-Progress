package com.example.Practice30_8_25.repository;

import com.example.Practice30_8_25.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {}
