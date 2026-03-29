package com.ts.test.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

public class CategorySvo {

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class Input {
        private Long id;
        private String startDate;
        private String endDate;
        private String creator;
        private String remark;
        private String keyword;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class Output {
        private String id;
        private String categoryName;
        private List<CategoryList> categoryList;
        private String registerDate;
    }

    @Data @Builder @NoArgsConstructor @AllArgsConstructor
    public static class CategoryList {
        private String menuId;
        private String menuDp1;
        private String menuDp2;
    }
}
