package com.zare.user_event_streaming.service;

import com.zare.user_event_streaming.dtos.requests.EventRequestDto;
import com.zare.user_event_streaming.dtos.responses.EventResponseDto;
import com.zare.user_event_streaming.dtos.responses.SummrizaedEventsDto;
import com.zare.user_event_streaming.model.Events;
import com.zare.user_event_streaming.repository.EventRepositrory;
import jdk.jfr.Event;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventsService {
    private final EventRepositrory eventRepositrory;

    public ResponseEntity<EventResponseDto> createEventToDb(EventRequestDto eventRequestDto, Long userId) {

        Events events=new Events();
        events.setEventType(eventRequestDto.getEventType());
        events.setCategory(eventRequestDto.getCategory());
        events.setTimestamp(LocalDateTime.now());
        events.setProductId(eventRequestDto.getProductId());
        events.setUserId(userId);
        eventRepositrory.save(events);

        EventResponseDto eventResponseDto=new EventResponseDto();
        eventResponseDto.setEventType(events.getEventType());
        eventResponseDto.setCategory(events.getCategory());
        eventResponseDto.setProductId(events.getProductId());
        eventResponseDto.setTimestamp(events.getTimestamp());
        return new ResponseEntity<>(eventResponseDto, HttpStatus.OK);
    }

    @Cacheable("eventsCache")
    public ResponseEntity<List<EventResponseDto>>  getAllEvents(Long userId,String category,Long productId,String eventType,String direction) {
        List<EventResponseDto> eventResponseDtos=new ArrayList<>();
        log.info("in here");
        if(!direction.equals("ASC")|| !direction.equals("DESC")){
            return new ResponseEntity<>(eventResponseDtos, HttpStatus.BAD_REQUEST);
        }
        List<Events> events=new ArrayList<>((eventRepositrory.findEventWithFilter(category,userId,productId,eventType,direction)));

        for(Events event:events){
            EventResponseDto eventResponseDto=new EventResponseDto();
            eventResponseDto.setEventType(event.getEventType());
            eventResponseDto.setCategory(event.getCategory());
            eventResponseDto.setProductId(event.getProductId());
            eventResponseDto.setTimestamp(event.getTimestamp());
            eventResponseDtos.add(eventResponseDto);

        }
        return new ResponseEntity<>(eventResponseDtos, HttpStatus.OK);
    }

    public ResponseEntity<List<SummrizaedEventsDto>> getSummrizaedEvents(String category){
        List<Object[]> rawRows = eventRepositrory.getSummraizedEvents(category);
        List<SummrizaedEventsDto> dtos = rawRows.stream()
                .map(row -> {
                    // Ensure correct casting based on the order of the SQL selection
                    Long view = (Long) row[0];
                    Long add_to_cart = (Long) row[1];
                    // Note: COUNT() in JPQL often returns Long, be careful with native queries (BigInteger/BigDecimal)
                    Long purchase = (Long) row[2];

                    return new SummrizaedEventsDto(view,add_to_cart , purchase);
                })
                .collect(Collectors.toList());

        return new ResponseEntity<>(dtos, HttpStatus.OK);

    }


}
