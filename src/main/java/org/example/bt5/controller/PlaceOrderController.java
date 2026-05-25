package org.example.bt5.controller;

import jakarta.validation.Valid;
import org.example.bt5.dto.PlaceOrderRequest;
import org.example.bt5.entity.StockOrder;
import org.example.bt5.service.PlaceOrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@Validated
public class PlaceOrderController {

    private final PlaceOrderService placeOrderService;

    public PlaceOrderController(PlaceOrderService placeOrderService) {
        this.placeOrderService = placeOrderService;
    }

    @PostMapping("/place")
    public ResponseEntity<StockOrder> placeOrder(
            @RequestHeader("X-User") String username,
            @Valid @RequestBody PlaceOrderRequest req) {

        StockOrder saved = placeOrderService.placeOrder(req, username);
        return ResponseEntity.status(HttpStatus.OK).body(saved);
    }
}

