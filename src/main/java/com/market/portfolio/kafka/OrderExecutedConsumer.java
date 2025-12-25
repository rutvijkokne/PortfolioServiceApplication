package com.market.portfolio.kafka;

import com.market.portfolio.event.OrderExecutedEvent;
import com.market.portfolio.service.PortfolioService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class OrderExecutedConsumer {

    private final PortfolioService service;
    private final ObjectMapper mapper=new ObjectMapper();

    public OrderExecutedConsumer(PortfolioService service) {
        this.service = service;
    }

    @KafkaListener(topics = "order-executed",groupId = "portfolio-service")
    public void consume(String message){
        try {
            System.out.println("Received Kafka message: " + message);

            OrderExecutedEvent event=mapper.readValue(message, OrderExecutedEvent.class);
            service.updatePortfolio(event);
        }catch (Exception e){
            throw new RuntimeException("Failed to process order executed event",e);
        }
    }
}
