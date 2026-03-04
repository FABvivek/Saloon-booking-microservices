package com.vivek.booking.service.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;

@Data
public class BookingRequest {
    private LocalDateTime startTime; // ISO format
    private LocalDateTime endTime;   // ISO format
    private Set<Long> serviceIds;

}
