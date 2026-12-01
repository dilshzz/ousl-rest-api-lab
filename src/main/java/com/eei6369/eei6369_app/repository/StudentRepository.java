package com.eei6369.eei6369_app.repository;

import com.eei6369.eei6369_app.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    
}
