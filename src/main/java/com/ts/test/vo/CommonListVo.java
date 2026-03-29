package com.ts.test.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommonListVo<T> {
    private List<T> list;
    private int totalCount;

    public static <T> CommonListVo<T> of(List<T> list) {
        return new CommonListVo<>(list, list != null ? list.size() : 0);
    }
}
