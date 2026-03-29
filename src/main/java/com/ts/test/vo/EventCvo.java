package com.ts.test.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

public class EventCvo {

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Input {
        private String type;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Output {
        private String id;
        private String eventName;
        private List<String> vendorList;

        public static Output from(EventSvo.Output svo) {
            if (svo == null) return null;
            return Output.builder()
                    .id(svo.getId())
                    .eventName("PM " + svo.getEventName())
                    .vendorList(svo.getVendorList())
                    .build();
        }
    }
}
