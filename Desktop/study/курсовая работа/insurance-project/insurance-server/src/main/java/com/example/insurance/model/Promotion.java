package com.example.insurance.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Promotion {
    @Id @GeneratedValue
    private Long id;
    private String title;
    private String description;
}