package com.market.portfolio.controller;

import com.market.portfolio.model.Portfolio;
import com.market.portfolio.service.PortfolioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/portfolio")
public class PortfolioController {

    private final PortfolioService service;

    public PortfolioController(PortfolioService service) {
        this.service = service;
    }

    @GetMapping("/{userId}")
    public List<Portfolio> getPortfolio(@PathVariable String userId) {
        return service.getPortfolio(userId);
    }
}
