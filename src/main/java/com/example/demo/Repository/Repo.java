package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Pageable;
import com.example.demo.DTO.StudentDTO;
import com.example.demo.Entity.Student;

public interface Repo extends JpaRepository<Student, Integer> {

}