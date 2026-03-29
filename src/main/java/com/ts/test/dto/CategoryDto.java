package com.ts.test.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDto {
    private String id;
    private String name;
    private String type; // GENERAL, SPECIAL 등 구분용
    private LocalDateTime regDate; // 추가: 등록일 (DTO)
}
