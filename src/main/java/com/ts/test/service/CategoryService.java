package com.ts.test.service;

import com.ts.test.vo.CategorySvo;
import com.ts.test.vo.CommonListVo;
import org.springframework.stereotype.Service;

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
        rawList.add(new CategorySvo.CategoryList("M002", "Main", "Sub 2"));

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
                .build();
    }

    public CommonListVo<CategorySvo.Output> getAllCategories() {
        // 비즈니스 로직 수행 후 SVO 리스트 반환 시 제네릭 사용
        List<CategorySvo.Output> list = new ArrayList<>();
        // ... 임시 데이터 추가 ...
        list.add(new CategorySvo.Output("TS_C1", "Electronics", new ArrayList<>()));
        list.add(new CategorySvo.Output("TS_C2", "Clothing", new ArrayList<>()));

        return CommonListVo.of(list);
    }
}
