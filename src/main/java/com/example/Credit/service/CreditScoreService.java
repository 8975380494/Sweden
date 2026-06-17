package com.example.Credit.service;

import com.example.Credit.dto.CreditScoreDTO;
import com.example.Credit.entity.CreditScore;
import com.example.Credit.repository.CreditScoreRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CreditScoreService {

    private final CreditScoreRepository creditScoreRepository;

    public CreditScoreService(CreditScoreRepository creditScoreRepository) {
        this.creditScoreRepository = creditScoreRepository;
    }
    @Cacheable(value = "credit_score", key = "#id")
    public CreditScoreDTO getCreditScoreById(Integer id) {

        System.out.println("Fetching from MySQL...");

        CreditScore entity = creditScoreRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("CreditScore not found with id: " + id));

        return convertToDTO(entity);
    }

    // SAVE
    @CachePut(value="credit_score", key="#result.userId")
    public CreditScoreDTO saveCreditScore(CreditScoreDTO dto) {
        CreditScore entity = convertToEntity(dto);
        CreditScore saved = creditScoreRepository.save(entity);
        return convertToDTO(saved);
    }

    // GET ALL
    public List<CreditScoreDTO> getAllCreditScores() {
        return creditScoreRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // GET BY ID

    // DELETE
    @CacheEvict(value="credit_score", key="#id")
    public void deleteCreditScoreById(Integer id) {
        creditScoreRepository.deleteById(id);
    }

    // ---------------- DTO MAPPERS ----------------

    private CreditScoreDTO convertToDTO(CreditScore entity) {
        CreditScoreDTO dto = new CreditScoreDTO();
        dto.setUserId(entity.getUserId());
        dto.setScore(entity.getScore());
        dto.setDate(entity.getDate());
        return dto;
    }

    private CreditScore convertToEntity(CreditScoreDTO dto) {
        CreditScore entity = new CreditScore();
        entity.setUserId(dto.getUserId());
        entity.setScore(dto.getScore());
        entity.setDate(dto.getDate());
        return entity;
    }
}