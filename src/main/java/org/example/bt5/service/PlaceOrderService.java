package org.example.bt5.service;

import org.example.bt5.dto.PlaceOrderRequest;
import org.example.bt5.entity.StockOrder;
import org.example.bt5.exception.MarginViolationException;
import org.example.bt5.repository.StockOrderRepository;
import org.springframework.stereotype.Service;

@Service
public class PlaceOrderService {

    private final StockOrderRepository stockOrderRepository;

    // reference price assumed to be 100.0 per requirement
    private static final double REFERENCE_PRICE = 100.0;

    public PlaceOrderService(StockOrderRepository stockOrderRepository) {
        this.stockOrderRepository = stockOrderRepository;
    }

    // Core business logic only: save order after aspects pass
    public StockOrder placeOrder(PlaceOrderRequest req, String username) {
        // margin check: if price deviates more than 7% from reference -> error
        double deviation = Math.abs(req.getPrice() - REFERENCE_PRICE) / REFERENCE_PRICE;
        if (deviation > 0.07) {
            throw new MarginViolationException("Order price deviates more than 7% from reference price");
        }

        StockOrder o = new StockOrder();
        o.setStockCode(req.getStockCode());
        o.setQuantity(req.getQuantity());
        o.setPrice(req.getPrice());
        o.setOrderType(req.getOrderType());

        return stockOrderRepository.save(o);
    }
}

