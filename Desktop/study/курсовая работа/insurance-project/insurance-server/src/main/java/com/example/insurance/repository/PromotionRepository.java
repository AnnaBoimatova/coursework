package com.example.insurance.repository;
import com.example.insurance.model.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PromotionRepository extends JpaRepository<Promotion, Long> {}