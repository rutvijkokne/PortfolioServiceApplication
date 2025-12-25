package com.market.portfolio.event;

public record OrderExecutedEvent (Long orderId, String userId, String symbol, Integer quantity, String type) {
}
