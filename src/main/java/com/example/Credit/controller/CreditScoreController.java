package com.example.Credit.controller;





import com.example.Credit.dto.CreditScoreDTO;
import com.example.Credit.service.CreditScoreService;


import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/creditscores")

public class CreditScoreController {

    private final CreditScoreService creditScoreService;



    public CreditScoreController(CreditScoreService creditScoreService) {
        this.creditScoreService = creditScoreService;
    }

    // CREATE
    @PostMapping
    public CreditScoreDTO createCreditScore(@RequestBody CreditScoreDTO dto) {
        return creditScoreService.saveCreditScore(dto);
    }

    // GET ALL
    @GetMapping
    public List<CreditScoreDTO> getAllCreditScores() {
        return creditScoreService.getAllCreditScores();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public CreditScoreDTO getCreditScoreById(@PathVariable Integer id) {
        return creditScoreService.getCreditScoreById(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @CacheEvict(cacheNames = "product", key = "#id", beforeInvocation = true)
    public void deleteCreditScore(@PathVariable Integer id) {
        creditScoreService.deleteCreditScoreById(id);
    }
}