package com.ts.test.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDetailCvo {
    private ProductCvo.Output product;
    private CategoryCvo.Output category;
    private StockCvo.Output stock;
}
