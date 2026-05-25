package org.example.bt5.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import org.example.bt5.validation.LotSize;

public class PlaceOrderRequest {

    @NotNull
    @Pattern(regexp = "[A-Z]{3}", message = "stockCode must be 3 uppercase letters")
    private String stockCode;

    @NotNull
    @Min(value = 1, message = "quantity must be positive")
    @LotSize
    private Integer quantity;

    @NotNull
    private Double price;

    @NotNull
    @Pattern(regexp = "BUY|SELL", message = "orderType must be BUY or SELL")
    private String orderType;

    public String getStockCode() {
        return stockCode;
    }

    public void setStockCode(String stockCode) {
        this.stockCode = stockCode;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }
}

