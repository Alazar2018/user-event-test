package com.zare.user_event_streaming.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class SummrizaedEventsDto {

    private Long view;
    private Long addToCart;
    private Long purchase;
}
