package com.Students.Students.Repository;

import com.Students.Students.Model.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Students, Long> {
    // Spring Data JPA proveerá automáticamente métodos como save(), findById(), findAll(), etc.
}