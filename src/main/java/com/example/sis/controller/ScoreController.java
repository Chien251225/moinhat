package com.example.sis.controller;

import com.example.sis.entity.Score;
import com.example.sis.service.ScoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/scores")
public class ScoreController {

    @Autowired
    private ScoreService service;

    @PostMapping
    public Score add(@RequestBody Score s) {
        return service.addScore(s);
    }

    @GetMapping("/top5/{subjectId}")
    public List<Score> top5(@PathVariable String subjectId) {
        return service.getTop5BySubject(subjectId);
    }
}
