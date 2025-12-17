package com.example.insurance.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Faq {
    @Id @GeneratedValue
    private Long id;
    private String question;
    private String answer;
}