package com.vivek.booking.service.Services;

import com.vivek.booking.service.Domain.BookinStatus;
import com.vivek.booking.service.dto.BookingRequest;
import com.vivek.booking.service.dto.SalonDTO;
import com.vivek.booking.service.dto.ServiceDTO;
import com.vivek.booking.service.dto.UserDTO;
import com.vivek.booking.service.modal.Booking;
import com.vivek.booking.service.modal.SalonReport;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface BookingService {
    Booking createBooking(BookingRequest booking,
                          UserDTO user,
                          SalonDTO salon,
                          Set<ServiceDTO> serviceDTOSet) throws Exception;

    List<Booking> getBookingsByCustomer(Long customerId);

    List<Booking> getBookingsBySalon(Long salonId);

    Booking getBookingById(Long id);

    Booking updateBookingStatus(Long bookingId, BookinStatus status);

    List<Booking> getBookingsByDate(LocalDate date, Long salonId);

    SalonReport getSalonReport(Long salonId);

}
