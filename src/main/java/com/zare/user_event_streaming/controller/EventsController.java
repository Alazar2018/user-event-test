package com.zare.user_event_streaming.controller;

import com.zare.user_event_streaming.dtos.requests.EventRequestDto;
import com.zare.user_event_streaming.dtos.responses.EventResponseDto;
import com.zare.user_event_streaming.dtos.responses.SummrizaedEventsDto;
import com.zare.user_event_streaming.model.User;
import com.zare.user_event_streaming.service.EventsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventsController {
    private final EventsService eventsService;

    @PostMapping("/create")
    public ResponseEntity<EventResponseDto> createEvent(@RequestBody EventRequestDto eventRequestDto)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        User currentUser = (User) authentication.getPrincipal();

       return eventsService.createEventToDb(eventRequestDto, Long.valueOf(currentUser.getId()));
    }
    @GetMapping("")
    public ResponseEntity<List<EventResponseDto>> getAllEvents(@RequestParam(required = false) String category,
                                                               @RequestParam(required = false) String eventType,
                                                               @RequestParam(required = false,defaultValue = "ASC") String direction,
                                                               @RequestParam(required = false) Long userId,
                                                               @RequestParam(required = false) Long productId
                                                               )

    {
        return eventsService.getAllEvents(userId,category,productId,eventType,direction);
    }
    @GetMapping("/recent")
    public ResponseEntity<List<EventResponseDto>> getRecentEvents(@RequestParam(required = false) String category,
                                                                  @RequestParam(required = false) String eventType,
                                                                  @RequestParam(required = false,defaultValue = "ASC") String direction,
                                                                  @RequestParam(required = false) Long userId,
                                                                  @RequestParam(required = false) Long productId){
        return eventsService.getAllEvents(userId,category,productId,eventType,direction);
    }
    @GetMapping("/summary")
    public ResponseEntity<List<SummrizaedEventsDto>> getSummraizedEvent(@RequestParam(required = false) String category){

        return eventsService.getSummrizaedEvents(category);
    }



}
