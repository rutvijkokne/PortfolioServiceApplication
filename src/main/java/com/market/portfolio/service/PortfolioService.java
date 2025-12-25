package com.market.portfolio.service;

import com.market.portfolio.event.OrderExecutedEvent;
import com.market.portfolio.model.Portfolio;
import com.market.portfolio.repository.PortfolioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PortfolioService {

    private final PortfolioRepository repository;

    public PortfolioService(PortfolioRepository repository) {
        this.repository = repository;
    }

    public void updatePortfolio(OrderExecutedEvent event) {
        Portfolio portfolio =repository.findByUserIdAndSymbol(event.userId(),event.symbol())
                .orElseGet(() -> {
                   Portfolio newPortfolio=new Portfolio();
                   newPortfolio.setUserId(event.userId());
                   newPortfolio.setSymbol(event.symbol());
                   newPortfolio.setQuantity(0);
                   return newPortfolio;
                });
        int updatedQuantity = event.type().equalsIgnoreCase("BUY") ?
                portfolio.getQuantity() + event.quantity() :
                portfolio.getQuantity() - event.quantity();
        portfolio.setQuantity(updatedQuantity);
        System.out.println("Saving portfolio for user="
                + event.userId() + ", symbol=" + event.symbol());
        repository.save(portfolio);
    }

    public List<Portfolio> getPortfolio(String userId) {
        return repository.findByUserId(userId);
    }

}
