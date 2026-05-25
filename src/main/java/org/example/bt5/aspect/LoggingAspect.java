package org.example.bt5.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

    @Before("execution(* org.example.bt5.service.PlaceOrderService.placeOrder(..))")
    public void logBefore(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        // args[0] is PlaceOrderRequest, args[1] is username
        System.out.println("[LoggingAspect] Incoming placeOrder request: " + java.util.Arrays.toString(args));
    }
}

