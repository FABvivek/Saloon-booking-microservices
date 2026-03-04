package com.vivek.booking.service.dto;

import com.vivek.booking.service.Domain.BookinStatus;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;

@Data
public class BookingDTO {

    private Long id;

    private Long salonId;

    private Long customerId;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Set<Long> serviceIds;

    private BookinStatus status = BookinStatus.PENDING;


}
