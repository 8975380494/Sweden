package com.example.Credit.repository;

import com.example.Credit.entity.CreditScore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CreditScoreRepository extends JpaRepository<CreditScore, Integer> {

    List<CreditScore> findByUserId(int userId);

    void deleteByUserId(int userId);

    CreditScore findTopByUserIdOrderByDateDesc(int userId);

    List<CreditScore> findByLastUpdatedBefore(LocalDateTime dateTime);
}