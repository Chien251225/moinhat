package com.example.sis.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Subject {
    @Id
    private String subjectId;
    private String subjectCode;
    private String subjectName;
    private int credit;
}
