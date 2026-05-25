package org.example.bt5.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import org.example.bt5.exception.MarketClosedException;

import java.time.LocalTime;

@Aspect
@Component
@Order(2)
public class TradingTimeAspect {

    private static final LocalTime OPEN = LocalTime.of(9, 0);
    private static final LocalTime CLOSE = LocalTime.of(15, 0);

    @Before("execution(* org.example.bt5.service.PlaceOrderService.placeOrder(..))")
    public void checkTradingTime() {
        LocalTime now = LocalTime.now();
        if (now.isBefore(OPEN) || now.isAfter(CLOSE)) {
            throw new MarketClosedException("Market is closed. Allowed trading hours: 09:00-15:00");
        }
    }
}

