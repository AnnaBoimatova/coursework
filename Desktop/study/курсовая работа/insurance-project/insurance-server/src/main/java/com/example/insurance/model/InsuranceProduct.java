package com.example.insurance.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InsuranceProduct {
    @Id @GeneratedValue
    private Long id;
    private String name;
    private String description;
    private Double cost;
}