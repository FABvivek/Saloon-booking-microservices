package com.vivek.booking.service.modal;

import lombok.Data;

@Data
public class SalonReport {
    private Long salonId;
    private String salonName;
    private Integer totalBookings;
    private int totalEarnings;
    private Integer cancelledBookings;

    private Double totalRefunds;
}
