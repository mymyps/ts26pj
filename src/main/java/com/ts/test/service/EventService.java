package com.ts.test.service;

import com.ts.test.vo.CommonListVo;
import com.ts.test.vo.EventSvo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EventService {

    public CommonListVo<EventSvo.Output> getEvents(EventSvo.Input svoInput) {
        List<String> vendors = new ArrayList<>();
        vendors.add("Samsung");
        vendors.add("Apple");

        List<EventSvo.Output> list = new ArrayList<>();
        list.add(new EventSvo.Output("E01", "Summer Electronics Festival", vendors));
        list.add(new EventSvo.Output("E02", "New Audio Launching", new ArrayList<>()));

        return CommonListVo.of(list);
    }
}
