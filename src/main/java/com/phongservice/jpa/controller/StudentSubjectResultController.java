package com.phongservice.jpa.controller;

import com.phongservice.jpa.entity.StudentSubjectResult;
import com.phongservice.jpa.repository.StudentSubjectResultRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
public class StudentSubjectResultController {

    private final StudentSubjectResultRepository repo;

    public StudentSubjectResultController(StudentSubjectResultRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<StudentSubjectResult> getAll() {
        return repo.findAll();
    }

}