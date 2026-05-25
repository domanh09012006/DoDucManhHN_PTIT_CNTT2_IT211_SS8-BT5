package org.example.bt5.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import org.example.bt5.exception.InsufficientFundsException;
import org.example.bt5.repository.AccountBalanceRepository;
import org.example.bt5.dto.PlaceOrderRequest;

@Aspect
@Component
@Order(3)
public class BalanceValidationAspect {

    private final AccountBalanceRepository accountBalanceRepository;

    public BalanceValidationAspect(AccountBalanceRepository accountBalanceRepository) {
        this.accountBalanceRepository = accountBalanceRepository;
    }

    @Before("execution(* org.example.bt5.service.PlaceOrderService.placeOrder(..)) && args(req, username)")
    public void checkBalance(PlaceOrderRequest req, String username) {
        double required = req.getPrice() * req.getQuantity();
        var opt = accountBalanceRepository.findById(username);
        double avail = opt.map(a -> a.getCashAvailable()).orElse(0.0);
        if (avail < required) {
            throw new InsufficientFundsException("Insufficient funds. Required: " + required + ", Available: " + avail);
        }
    }
}

