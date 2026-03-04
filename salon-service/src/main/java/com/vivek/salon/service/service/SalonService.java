package com.vivek.salon.service.service;

import com.vivek.salon.service.modal.Salon;
import com.vivek.salon.service.payload.dto.SalonDTO;
import com.vivek.salon.service.payload.dto.UserDTO;

import java.util.List;

public interface SalonService {
    Salon createSalon(SalonDTO salon, UserDTO user);

    Salon updateSalon(SalonDTO salon, UserDTO user,Long salonId) throws Exception;

    List<Salon> getAllSalones();

    Salon getSalonById(Long salonId);

    Salon getSalonByUwnerId(Long salonId);

    List<Salon> searchSalonByCity(String city);



}
