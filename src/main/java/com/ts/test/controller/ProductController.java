package com.ts.test.controller;

import com.ts.test.service.CategoryService;
import com.ts.test.service.ProductService;
import com.ts.test.service.StockService;
import com.ts.test.vo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final StockService stockService;

    @PostMapping
    public ResponseEntity<ProductCvo.Output> createProduct(@RequestBody ProductCvo.Input cvoInput) {
        ProductSvo.Input svoInput = ProductSvo.Input.builder()
                .productName(cvoInput.getName())
                .productPrice(cvoInput.getPrice())
                .productDescription(cvoInput.getDescription())
                .build();

        ProductSvo.Output savedSvo = productService.saveProduct(svoInput);

        return ResponseEntity.ok(ProductCvo.Output.builder()
                .id(savedSvo.getId())
                .name(savedSvo.getProductName())
                .price(savedSvo.getProductPrice())
                .description(savedSvo.getProductDescription())
                .build());
    }

    @GetMapping("/{id}/detail")
    public ResponseEntity<ProductDetailCvo> getProductDetail(
            @PathVariable Long id,
            @ModelAttribute CategoryCvo.Input categoryInput) {

        categoryInput.setId(id);

        CategorySvo.Input svoInput = CategorySvo.Input.builder()
                .id(categoryInput.getId())
                .searchType(categoryInput.getSearchType())
                .keyword(categoryInput.getKeyword())
                .sortOrder(categoryInput.getSortOrder())
                .page(categoryInput.getPage())
                .size(categoryInput.getSize())
                .build();

        CategorySvo.Output categorySvo = categoryService.getCategoryByProductId(svoInput);
        ProductSvo.Output product = productService.getProductById(id);
        StockSvo.Output stock = stockService.getStockByProductId(id);

        // [중요] 변환 로직이 VO 내부의 from 메서드로 격리되어 컨트롤러가 매우 깔끔해짐
        CategoryCvo.Output categoryCvo = CategoryCvo.Output.from(categorySvo);

        ProductDetailCvo response = ProductDetailCvo.builder()
                .product(ProductCvo.Output.builder()
                        .id(product.getId())
                        .name(product.getProductName())
                        .price(product.getProductPrice())
                        .description(product.getProductDescription())
                        .build())
                .category(categoryCvo)
                .stock(StockCvo.Output.builder()
                        .productId(stock.getProductId())
                        .quantity(stock.getQuantity())
                        .build())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<CommonListVo<ProductCvo.Output>> getAllProducts() {
        ProductSvo.ListOutput svoListOutput = productService.getAllProducts();

        // Product도 제네릭 리스트 형태로 변환하여 반환 가능
        List<ProductCvo.Output> cvoList = svoListOutput.getProductList().stream()
                .map(svo -> ProductCvo.Output.builder()
                        .id(svo.getId())
                        .name(svo.getProductName())
                        .price(svo.getProductPrice())
                        .description(svo.getProductDescription())
                        .build())
                .collect(Collectors.toList());

        return ResponseEntity.ok(CommonListVo.of(cvoList));
    }

    @GetMapping("/categories")
    public ResponseEntity<CommonListVo<CategoryCvo.Output>> getAllCategories() {
        // 1. 서비스에서 제네릭 SVO 리스트 수신
        CommonListVo<CategorySvo.Output> svoList = categoryService.getAllCategories();

        // 2. SVO 리스트 -> CVO 리스트로 한 번에 변환
        List<CategoryCvo.Output> cvoList = svoList.getList().stream()
                .map(CategoryCvo.Output::from) // VO 내부의 팩토리 메서드 활용
                .collect(Collectors.toList());

        // 3. 제네릭 공통 객체에 담아 반환
        return ResponseEntity.ok(CommonListVo.of(cvoList));
    }
}
