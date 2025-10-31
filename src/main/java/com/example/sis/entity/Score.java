package com.example.sis.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Score {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentId;
    private String subjectId;
    private double score1;
    private double score2;

    public double getGrade() {
        return 0.3 * score1 + 0.7 * score2;
    }

    public String getLetterGrade() {
        double g = getGrade();
        if (g >= 8.0) return "A";
        else if (g >= 6.0) return "B";
        else if (g >= 4.0) return "C";
        else return "F";
    }
}
