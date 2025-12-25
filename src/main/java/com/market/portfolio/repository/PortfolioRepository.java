package com.market.portfolio.repository;

import com.market.portfolio.model.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PortfolioRepository extends JpaRepository<Portfolio, Long> {

    List<Portfolio> findByUserId(String userId);

    Optional<Portfolio> findByUserIdAndSymbol(String userId, String symbol);
}
