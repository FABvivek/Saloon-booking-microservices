package com.vivek.booking.service.mapper;

import com.vivek.booking.service.dto.BookingDTO;
import com.vivek.booking.service.modal.Booking;

public class BookingMapper {

    public static BookingDTO toDTO(Booking booking){
        BookingDTO dto = new BookingDTO();
        dto.setId(booking.getId());
        dto.setCustomerId(booking.getCustomerId());
        dto.setSalonId(booking.getSalonId());
        dto.setStartTime(booking.getStartTime());
        dto.setEndTime(booking.getEndTime());
        dto.setServiceIds(booking.getServiceIds());
        dto.setStatus(booking.getStatus());
        dto.setServiceIds(booking.getServiceIds());

        return dto;
    }
}
