package com.vivek.Payload.dto;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BookingSlotsDTO {
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
