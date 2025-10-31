package com.example.sis.service;

import com.example.sis.entity.Subject;
import com.example.sis.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository repo;

    public Subject addSubject(Subject s) {
        return repo.save(s);
    }

    public List<Subject> getAll() {
        return repo.findAll();
    }

    public Subject getById(String id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteById(String id) {
        repo.deleteById(id);
    }
}
