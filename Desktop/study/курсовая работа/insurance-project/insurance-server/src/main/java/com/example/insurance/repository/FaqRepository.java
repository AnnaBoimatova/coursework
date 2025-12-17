package com.example.insurance.repository;
import com.example.insurance.model.Faq;
import org.springframework.data.jpa.repository.JpaRepository;
public interface FaqRepository extends JpaRepository<Faq, Long> {}