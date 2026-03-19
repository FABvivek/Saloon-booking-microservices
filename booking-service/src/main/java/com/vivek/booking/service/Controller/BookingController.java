package com.vivek.booking.service.Controller;

import com.vivek.booking.service.Domain.BookinStatus;
import com.vivek.booking.service.Services.BookingService;
import com.vivek.booking.service.dto.*;
import com.vivek.booking.service.mapper.BookingMapper;
import com.vivek.booking.service.modal.Booking;
import com.vivek.booking.service.modal.SalonReport;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<Booking> createBooking(
            @RequestBody BookingRequest bookingRequest,
            @RequestParam Long salonId
            ) throws Exception {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);
        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(salonId);
        salonDTO.setOpeningTime(LocalTime.of(9, 0));
        salonDTO.setClosingTime(LocalTime.of(23, 0));


        Set<ServiceDTO> serviceDTOSet = new HashSet<>();
        ServiceDTO serviceDTO = new ServiceDTO();
        serviceDTO.setId(1L);
        serviceDTO.setPrice(399);
        serviceDTO.setDuration(45);
        serviceDTO.setName("Hair cut for men");
        serviceDTOSet.add(serviceDTO);

        Booking booking=bookingService.createBooking(bookingRequest, userDTO, salonDTO, serviceDTOSet);

        return ResponseEntity.ok(booking);
    }

    @GetMapping("/customer")
    public ResponseEntity<Set<BookingDTO>> getBookingsByCustomer(){
        List<Booking> bookings = bookingService.getBookingsByCustomer(1L);

        return ResponseEntity.ok(getBookingDTOs(bookings));

    }
    @GetMapping("/salons")
    public ResponseEntity<Set<BookingDTO>> getBookingsBySalon(){
        List<Booking> bookings = bookingService.getBookingsBySalon(1L);

        return ResponseEntity.ok(getBookingDTOs(bookings));

    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingDTO> getBookingsById(@PathVariable Long bookingId){
        Booking booking = bookingService.getBookingById(bookingId);

        return ResponseEntity.ok(BookingMapper.toDTO(booking));

    }

    @PutMapping("/{bookingId}/status")
    public ResponseEntity<BookingDTO>updateBookingStatus(
            @PathVariable Long bookingId,
            @RequestParam BookinStatus status
    ){

        Booking updatedBooking = bookingService.updateBookingStatus(bookingId, status);

        return ResponseEntity.ok(BookingMapper.toDTO(updatedBooking));
    }

    @GetMapping("/slots/salon/{salonId}/date/{date}")
    public ResponseEntity<List<BookingSlotsDTO>> getBookedSlot(@PathVariable Long salonId, @RequestParam LocalDate date){
        List<Booking> bookings = bookingService.getBookingsByDate(date, salonId);

        List<BookingSlotsDTO>  slotsDTOS = bookings.stream()
                .map(booking -> {
                    BookingSlotsDTO bookingSlotsDTO = new BookingSlotsDTO();
                    bookingSlotsDTO.setStartTime(booking.getStartTime());
                    bookingSlotsDTO.setEndTime(booking.getEndTime());
                    return bookingSlotsDTO;
                })
                .collect(Collectors.toList());
        return ResponseEntity.ok(slotsDTOS);

    }

    @GetMapping("/report/{salonId}")
    public ResponseEntity<SalonReport> getSalonReport(@PathVariable Long salonId, @RequestParam(required = false) LocalDate date){
         SalonReport report = bookingService.getSalonReport(1L);



        return ResponseEntity.ok(report);

    }

























    private Set<BookingDTO> getBookingDTOs(List<Booking> bookings){
        return bookings.stream()
                .map(booking -> {

                    return BookingMapper.toDTO(booking);
                })
                .collect(Collectors.toSet());
    }



}
