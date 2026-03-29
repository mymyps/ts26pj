package com.ts.test.service;

import com.ts.test.dto.ProductDto;
import com.ts.test.vo.ProductSvo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    public ProductSvo.Output saveProduct(ProductSvo.Input svoInput) {
        ProductDto dto = ProductDto.builder()
                .id(1L)
                .name(svoInput.getProductName())
                .price(svoInput.getProductPrice())
                .description(svoInput.getProductDescription())
                .build();

        return ProductSvo.Output.builder()
                .id(dto.getId())
                .productName(dto.getName())
                .productPrice(dto.getPrice())
                .productDescription(dto.getDescription())
                .build();
    }

    public ProductSvo.Output getProductById(Long id) {
        ProductDto dto = new ProductDto(id, "Sample Product", 50000L, "Description");
        return ProductSvo.Output.builder()
                .id(dto.getId())
                .productName(dto.getName())
                .productPrice(dto.getPrice())
                .productDescription(dto.getDescription())
                .build();
    }

    public ProductSvo.ListOutput getAllProducts() {
        List<ProductDto> dtoList = new ArrayList<>();
        dtoList.add(new ProductDto(1L, "Laptop", 1200000L, "Powerful laptop"));
        dtoList.add(new ProductDto(2L, "Mouse", 30000L, "Wireless mouse"));

        List<ProductSvo.Output> productList = dtoList.stream()
                .map(dto -> ProductSvo.Output.builder()
                        .id(dto.getId())
                        .productName(dto.getName())
                        .productPrice(dto.getPrice())
                        .productDescription(dto.getDescription())
                        .build())
                .collect(Collectors.toList());

        return ProductSvo.ListOutput.builder()
                .productList(productList)
                .build();
    }
}
