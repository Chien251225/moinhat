package com.example.sis.repository;

import com.example.sis.entity.Score;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScoreRepository extends JpaRepository<Score, Long> {
    List<Score> findTop5BySubjectIdOrderByScoreDesc(String subjectId);
    List<Score> findBySubjectId(String subjectId);
}
