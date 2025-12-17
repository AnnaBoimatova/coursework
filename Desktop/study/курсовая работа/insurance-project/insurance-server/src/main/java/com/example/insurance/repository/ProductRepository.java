package com.example.insurance.repository;
import com.example.insurance.model.InsuranceProduct;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<InsuranceProduct, Long> {}