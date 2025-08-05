package com.example.demo.Repository;

import com.example.demo.Entitty.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByUserId(Long userId);
    List<Review> findByProjectId(Long projectId);
    List<Review> findByRatingGreaterThanEqual(BigDecimal rating);
}
