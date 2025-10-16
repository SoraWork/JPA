package com.phongservice.jpa.controller;

import com.phongservice.jpa.entity.Subject;
import com.phongservice.jpa.repository.SubjectRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
public class SubjectController {

    private final SubjectRepository repo;

    public SubjectController(SubjectRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Subject> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Subject create(@RequestBody Subject subject) {
        return repo.save(subject);
    }

    @GetMapping("/{id}")
    public Subject getById(@PathVariable int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Subject not found"));
    }

    @PutMapping("/{id}")
    public Subject update(@PathVariable int id, @RequestBody Subject newData) {
        return repo.findById(id)
                .map(s -> {
                    s.setSubjectName(newData.getSubjectName());
                    return repo.save(s);
                })
                .orElseThrow(() -> new RuntimeException("Subject not found"));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        repo.deleteById(id);
    }
}