package com.example.sis.controller;

import com.example.sis.entity.Subject;
import com.example.sis.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired
    private SubjectService service;

    @PostMapping
    public Subject add(@RequestBody Subject s) {
        return service.addSubject(s);
    }

    @GetMapping
    public List<Subject> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Subject getById(@PathVariable String id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        service.deleteById(id);
        return "Deleted subject with id: " + id;
    }
}
