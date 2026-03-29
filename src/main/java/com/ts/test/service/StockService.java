package com.ts.test.service;

import com.ts.test.vo.StockSvo;
import org.springframework.stereotype.Service;

@Service
public class StockService {
    public StockSvo.Output getStockByProductId(Long productId) {
        // Simulating DB find (Stock for specific product)
        return StockSvo.Output.builder()
                .productId(productId)
                .quantity(100)
                .build();
    }
}
