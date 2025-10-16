package com.phongservice.jpa.repository;

import com.phongservice.jpa.entity.StudentSubjectId;
import com.phongservice.jpa.entity.StudentSubjectResult;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentSubjectResultRepository extends JpaRepository<StudentSubjectResult, StudentSubjectId> {
}