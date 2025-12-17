package com.example.insurance.controller;

import com.example.insurance.model.*;
import com.example.insurance.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class ApiController {
    private final ProductRepository productRepo;
    private final PromotionRepository promotionRepo;
    private final FaqRepository faqRepo;
    private final LocationRepository locationRepo;

    public ApiController(ProductRepository productRepo, PromotionRepository promotionRepo,
                         FaqRepository faqRepo, LocationRepository locationRepo) {
        this.productRepo = productRepo;
        this.promotionRepo = promotionRepo;
        this.faqRepo = faqRepo;
        this.locationRepo = locationRepo;
    }

    @GetMapping("/products") public List<InsuranceProduct> products() { return productRepo.findAll(); }
    @GetMapping("/promotions") public List<Promotion> promotions() { return promotionRepo.findAll(); }
    @GetMapping("/faq") public List<Faq> faq() { return faqRepo.findAll(); }
    @GetMapping("/locations") public List<Location> locations() { return locationRepo.findAll(); }
}