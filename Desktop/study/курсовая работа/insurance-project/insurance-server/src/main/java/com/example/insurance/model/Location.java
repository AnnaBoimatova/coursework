package com.example.insurance.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Location {
    @Id @GeneratedValue
    private Long id;
    private String city;
    private Integer officesCount;
    private Integer agentsCount;
}