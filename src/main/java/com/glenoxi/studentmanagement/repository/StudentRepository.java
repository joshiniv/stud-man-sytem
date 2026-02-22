package com.glenoxi.studentmanagement.repository;

import com.glenoxi.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
