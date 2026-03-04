package com.vivek.salon.service.mapper;

import com.vivek.salon.service.modal.Salon;
import com.vivek.salon.service.payload.dto.SalonDTO;

public class SalonMapper {
    public  static SalonDTO toDTO(Salon salon) {

        SalonDTO salonDTO = new SalonDTO();
        salonDTO.setId(salon.getId());
        salonDTO.setName(salon.getName());
        salonDTO.setCity(salon.getCity());
        salonDTO.setAddress(salon.getAddress());
        salonDTO.setOwnerId(salon.getOwnerId());
        salonDTO.setEmail(salon.getEmail());
        salonDTO.setPhoneNumber(salon.getPhoneNumber());
        salonDTO.setOpeningTime(salon.getOpeningTime());
        salonDTO.setClosingTime(salon.getClosingTime());
        salonDTO.setImages(salon.getImages());
        return salonDTO;
    }
}
