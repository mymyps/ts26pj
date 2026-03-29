package com.ts.test.service;

import com.ts.test.dto.CategoryDto;
import com.ts.test.vo.CategorySvo;
import com.ts.test.vo.CommonListVo;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    public CategorySvo.Output getCategoryByProductId(CategorySvo.Input svoInput) {
        Long actualDbId = svoInput.getId() != null ? svoInput.getId() : 10L;
        String formattedId = "TS" + actualDbId;

        List<CategorySvo.CategoryList> rawList = new ArrayList<>();
        rawList.add(new CategorySvo.CategoryList("M001", "Main", "Sub 1"));
        
        List<CategorySvo.CategoryList> formattedSubList = rawList.stream()
                .map(item -> CategorySvo.CategoryList.builder()
                        .menuId("TS_" + item.getMenuId())
                        .menuDp1(item.getMenuDp1())
                        .menuDp2(item.getMenuDp2())
                        .build())
                .collect(Collectors.toList());

        return CategorySvo.Output.builder()
                .id(formattedId)
                .categoryName("Result for ID: " + actualDbId)
                .categoryList(formattedSubList)
                .registerDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")))
                .build();
    }

    public CommonListVo<CategorySvo.Output> getGeneralCategories(CategorySvo.Input svoInput) {
        List<CategoryDto> dtoList = new ArrayList<>();
        dtoList.add(new CategoryDto("G01", "Electronics", "GENERAL", LocalDateTime.now()));
        
        List<CategorySvo.Output> svoList = dtoList.stream()
                .map(dto -> CategorySvo.Output.builder()
                        .id(dto.getId())
                        .categoryName(dto.getName() + " (General)")
                        .categoryList(new ArrayList<>())
                        .registerDate(dto.getRegDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")))
                        .build())
                .collect(Collectors.toList());
        return CommonListVo.of(svoList);
    }

    public CommonListVo<CategorySvo.Output> getSpecialCategories(CategorySvo.Input svoInput) {
        List<CategoryDto> dtoList = new ArrayList<>();
        dtoList.add(new CategoryDto("S01", "Today's Deals", "SPECIAL", LocalDateTime.now()));
        
        List<CategorySvo.Output> svoList = dtoList.stream()
                .map(dto -> CategorySvo.Output.builder()
                        .id(dto.getId())
                        .categoryName(dto.getName() + " (Special)")
                        .categoryList(new ArrayList<>())
                        .registerDate(dto.getRegDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")))
                        .build())
                .collect(Collectors.toList());
        return CommonListVo.of(svoList);
    }
}
