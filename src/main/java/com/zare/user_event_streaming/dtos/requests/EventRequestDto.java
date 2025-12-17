package com.zare.user_event_streaming.dtos.requests;

import com.zare.user_event_streaming.enums.EventType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EventRequestDto {
    private EventType eventType;
    private Long productId;
    private String category;
}
