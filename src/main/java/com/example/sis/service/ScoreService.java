package com.example.sis.service;

import com.example.sis.entity.Score;
import com.example.sis.repository.ScoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class ScoreService {
    @Autowired
    private ScoreRepository repo;

    public Score addScore(Score s) {
        return repo.save(s);
    }

    public List<Score> getTop5BySubject(String subjectId) {
        return repo.findBySubjectId(subjectId).stream()
                .sorted(Comparator.comparingDouble(Score::getGrade).reversed())
                .limit(5)
                .toList();
    }
}
