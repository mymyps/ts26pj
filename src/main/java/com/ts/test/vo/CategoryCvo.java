package com.ts.test.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

public class CategoryCvo {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Input {
        private Long id;
        private String searchType;
        private String keyword;
        private String sortOrder;
        private Integer page;
        private Integer size;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Output {
        private String id;
        private String categoryName;
        private List<CategoryList> categoryList;

        /**
         * SVO -> CVO 변환 및 복잡한 계산 로직을 담당하는 팩토리 메서드
         */
        public static Output from(CategorySvo.Output svo) {
            if (svo == null) return null;

            // 예시: 여기서 복잡한 데이터 가공 및 계산 수행
            String finalName = svo.getCategoryName() + " [WEB-DISPLAY]";

            return Output.builder()
                    .id(svo.getId())
                    .categoryName(finalName)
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

            // 예시: 상위와 하위 메뉴 명칭을 결합하는 복잡한 로직이 있다고 가정
            String combinedDp = svoItem.getMenuDp1() + " > " + svoItem.getMenuDp2();

            return CategoryList.builder()
                    .menuId(svoItem.getMenuId())
                    .menuDp1(combinedDp)
                    .menuDp2(svoItem.getMenuDp2())
                    .build();
        }
    }
}
