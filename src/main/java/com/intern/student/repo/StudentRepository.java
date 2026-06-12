package com.intern.student.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.intern.student.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {

}
