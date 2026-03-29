package com.ts.test.controller;

import com.ts.test.service.CategoryService;
import com.ts.test.service.EventService;
import com.ts.test.vo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;
    private final EventService eventService;

    /**
     * Java Record를 사용한 통계 응답 구조 정의
     * 컨트롤러 내부나 패키지 레벨에 정의하여 전용 응답 객체로 활용합니다.
     */
    public record CategoryStatsResponse(
            CommonListVo<CategoryCvo.Output> generalCategories,
            CommonListVo<CategoryCvo.Output> specialCategories,
            CommonListVo<EventCvo.Output> events,
            int totalResultCount,
            String generatedAt
    ) {}

    /**
     * 비동기 호출 결과를 하나로 묶어 리턴하는 통계 서비스 (POST)
     */
    @PostMapping("/statistics")
    public ResponseEntity<CategoryStatsResponse> getCategoryStatistics(
            @RequestBody CategoryCvo.SpecialInput input) {

        // 1. 서비스 호출을 위한 SVO Input 생성
        CategorySvo.Input catSvoInput = CategorySvo.Input.builder()
                .startDate(input.getStartDate())
                .endDate(input.getEndDate())
                .keyword(input.getKeyword())
                .build();

        EventSvo.Input eventSvoInput = EventSvo.Input.builder()
                .eventType("ALL")
                .build();

        // 2. 각 서비스 호출 및 데이터 수신 (리스트 개수가 서로 달라도 상관없음)
        var generalSvoList = categoryService.getGeneralCategories(catSvoInput);
        var specialSvoList = categoryService.getSpecialCategories(catSvoInput);
        var eventSvoList = eventService.getEvents(eventSvoInput);

        // 3. SVO -> CVO 변환 로직 (기존 팩토리 메서드 활용)
        List<CategoryCvo.Output> generalCvoList = generalSvoList.getList().stream()
                .map(CategoryCvo.Output::from)
                .collect(Collectors.toList());

        List<CategoryCvo.Output> specialCvoList = specialSvoList.getList().stream()
                .map(CategoryCvo.Output::from)
                .collect(Collectors.toList());

        List<EventCvo.Output> eventCvoList = eventSvoList.getList().stream()
                .map(EventCvo.Output::from)
                .collect(Collectors.toList());

        // 4. Java Record를 사용하여 최종 결과 병합
        // 각 리스트의 크기가 2개, 4개 등으로 달라도 JSON에서 각각의 배열로 표현됩니다.
        CategoryStatsResponse response = new CategoryStatsResponse(
                CommonListVo.of(generalCvoList),
                CommonListVo.of(specialCvoList),
                CommonListVo.of(eventCvoList),
                generalCvoList.size() + specialCvoList.size() + eventCvoList.size(),
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/general")
    public ResponseEntity<CommonListVo<CategoryCvo.Output>> getGeneralCategories(
            @RequestBody CategoryCvo.GeneralInput cvoInput) {
        CategorySvo.Input svoInput = CategorySvo.Input.builder()
                .startDate(cvoInput.getStartDate())
                .endDate(cvoInput.getEndDate())
                .keyword(cvoInput.getKeyword())
                .build();
        var svoList = categoryService.getGeneralCategories(svoInput);
        List<CategoryCvo.Output> cvoList = svoList.getList().stream()
                .map(CategoryCvo.Output::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(CommonListVo.of(cvoList));
    }

    @PostMapping("/special")
    public ResponseEntity<CommonListVo<CategoryCvo.Output>> getSpecialCategories(
            @RequestBody CategoryCvo.SpecialInput cvoInput) {
        CategorySvo.Input svoInput = CategorySvo.Input.builder()
                .id(cvoInput.getId())
                .creator(cvoInput.getCreator())
                .remark(cvoInput.getRemark())
                .startDate(cvoInput.getStartDate())
                .endDate(cvoInput.getEndDate())
                .keyword(cvoInput.getKeyword())
                .build();
        var svoList = categoryService.getSpecialCategories(svoInput);
        List<CategoryCvo.Output> cvoList = svoList.getList().stream()
                .map(CategoryCvo.Output::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(CommonListVo.of(cvoList));
    }

    @PostMapping("/events")
    public ResponseEntity<CommonListVo<EventCvo.Output>> getEvents(
            @RequestBody EventCvo.Input cvoInput) {
        EventSvo.Input svoInput = EventSvo.Input.builder()
                .eventType(cvoInput.getType())
                .build();
        CommonListVo<EventSvo.Output> svoList = eventService.getEvents(svoInput);
        List<EventCvo.Output> cvoList = svoList.getList().stream()
                .map(EventCvo.Output::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(CommonListVo.of(cvoList));
    }
}
