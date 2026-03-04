package com.vivek.booking.service.Services.impl;

import com.vivek.booking.service.Domain.BookinStatus;
import com.vivek.booking.service.Repository.BookingRepository;
import com.vivek.booking.service.Services.BookingService;
import com.vivek.booking.service.dto.BookingRequest;
import com.vivek.booking.service.dto.SalonDTO;
import com.vivek.booking.service.dto.ServiceDTO;
import com.vivek.booking.service.dto.UserDTO;
import com.vivek.booking.service.modal.Booking;
import com.vivek.booking.service.modal.SalonReport;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    @Override
    public Booking createBooking(BookingRequest booking,
                                 UserDTO user,
                                 SalonDTO salon,
                                 Set<ServiceDTO> serviceDTOSet) throws Exception {
        int totalDuration = serviceDTOSet.stream().mapToInt(ServiceDTO::getDuration).sum();
        LocalDateTime startTime = booking.getStartTime();
        LocalDateTime endTime = startTime.plusMinutes(totalDuration);

        boolean isAvailable = isTimeSlotAvailable(salon, startTime, endTime);
        if(!isAvailable){
            throw new Exception("Selected time slot is not available. Please choose a different time.");
        }

        int totalPrice = serviceDTOSet.stream().mapToInt(ServiceDTO::getPrice).sum();
        Set<Long> idList = serviceDTOSet.stream().map(ServiceDTO::getId).collect(Collectors.toSet());

        Booking newBooking = new Booking();
        newBooking.setCustomerId(user.getId());
        newBooking.setSalonId(salon.getId());
        newBooking.setStartTime(startTime);
        newBooking.setEndTime(endTime);
        newBooking.setServiceIds(idList);
        newBooking.setStatus(BookinStatus.PENDING);
        newBooking.setTotalPrice(totalPrice);

        return bookingRepository.save(newBooking);





    }

    public boolean isTimeSlotAvailable(SalonDTO salonDTO,
                                       LocalDateTime bookingstartTime,
                                       LocalDateTime bookingendTime) throws Exception {

        List<Booking> existingBookings = getBookingsBySalon(salonDTO.getId());
        LocalDateTime salonOpenTime = salonDTO.getOpeningTime().atDate(bookingstartTime.toLocalDate());
        LocalDateTime salonCloseTime = salonDTO.getClosingTime().atDate(bookingendTime.toLocalDate());

        if(bookingstartTime.isBefore(salonOpenTime) || bookingendTime.isAfter(salonCloseTime)){
           throw new Exception("Booking time is outside of salon operating hours. Please choose a time between " + salonDTO.getOpeningTime() + " and " + salonDTO.getClosingTime());
        }

        for(Booking existingBooking : existingBookings){
            LocalDateTime existingBookingStartTime = existingBooking.getStartTime();
            LocalDateTime existingBookingEndTime = existingBooking.getEndTime();

            boolean isOverlapping =
                    bookingstartTime.isBefore(existingBookingEndTime) &&
                            bookingendTime.isAfter(existingBookingStartTime);

            if (isOverlapping) {
                return false; // immediately reject
            }

        }

        return true;

    }

    @Override
    public List<Booking> getBookingsByCustomer(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }

    @Override
    public List<Booking> getBookingsBySalon(Long salonId) {
        return bookingRepository.findBySalonId(salonId);
    }

    @Override
    public Booking getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        if(booking == null){
            throw new RuntimeException("Booking not found with id: " + id);
        }
        return booking;
    }

    @Override
    public Booking updateBookingStatus(Long bookingId, BookinStatus status) {
        Booking booking = getBookingById(bookingId);
        booking.setStatus(status);
        return bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getBookingsByDate(LocalDate date, Long salonId) {
        List<Booking> allBookings = getBookingsBySalon(salonId);
        if (date == null) {
            return allBookings;
        }
        return allBookings.stream().filter(booking -> isSameDate(booking.getStartTime(), date) || isSameDate(booking.getEndTime(),date)).collect(Collectors.toList());
    }

    private boolean isSameDate(LocalDateTime dateTime, LocalDate date) {
        return dateTime.toLocalDate().equals(date);
    }

    @Override
    public SalonReport getSalonReport(Long salonId) {
        List<Booking> bookings = getBookingsBySalon(salonId);
        int totalEarnings = bookings.stream()
                .mapToInt(Booking::getTotalPrice)
                .sum();
        Integer totalBookings = bookings.size();
        List<Booking> cancelledBookings = bookings.stream()
                .filter(booking -> booking.getStatus().equals(BookinStatus.CANCELLED))
                .collect(Collectors.toList());
        Double totalRefunds = cancelledBookings.stream()
                .mapToDouble(Booking::getTotalPrice)
                .sum();
        SalonReport report = new SalonReport();
        report.setSalonId(salonId);
        report.setCancelledBookings(cancelledBookings.size());
        report.setTotalRefunds(totalRefunds);
        report.setTotalEarnings(totalEarnings);
        report.setTotalBookings(totalBookings);
        return report;
    }
}
