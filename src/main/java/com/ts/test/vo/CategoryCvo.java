package com.ts.test.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

public class CategoryCvo {

    /**
     * 공통 검색 베이스 클래스 (재사용성)
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BaseInput {
        private String startDate;
        private String endDate;
        private String keyword;
    }

    /**
     * 일반 카테고리 전용 Input
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GeneralInput extends BaseInput {
        private String type;
    }

    /**
     * 특별 카테고리 전용 Input (필드 확장)
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class SpecialInput extends BaseInput {
        private Long id;
        private String creator;
        private String remark;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Output {
        private String id;
        private String categoryName;
        private List<CategoryList> categoryList;
        private String displayDate;

        public static Output from(CategorySvo.Output svo) {
            if (svo == null) return null;
            return Output.builder()
                    .id(svo.getId())
                    .categoryName(svo.getCategoryName() + " [WEB-DISPLAY]")
                    .displayDate("[Special Date: " + svo.getRegisterDate() + "]")
                    .categoryList(svo.getCategoryList().stream()
                            .map(CategoryList::from)
                            .collect(Collectors.toList()))
                    .build();
        }
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CategoryList {
        private String menuId;
        private String menuDp1;
        private String menuDp2;

        public static CategoryList from(CategorySvo.CategoryList svoItem) {
            if (svoItem == null) return null;
            return CategoryList.builder()
                    .menuId(svoItem.getMenuId())
                    .menuDp1(svoItem.getMenuDp1() + " > " + svoItem.getMenuDp2())
                    .menuDp2(svoItem.getMenuDp2())
                    .build();
        }
    }
}
