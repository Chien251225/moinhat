package com.example.sis.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    private String studentId;
    private String studentCode;
    private String fullName;
    private String address;
}
