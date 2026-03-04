package com.vivek.salon.service.service.impl;

import com.vivek.salon.service.Repository.SalonRepository;
import com.vivek.salon.service.modal.Salon;
import com.vivek.salon.service.payload.dto.SalonDTO;
import com.vivek.salon.service.payload.dto.UserDTO;
import com.vivek.salon.service.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SalonServiceImpl implements SalonService {

    private final SalonRepository salonRepository;

    @Override
    public Salon createSalon(SalonDTO req, UserDTO user) {
        Salon salon = new Salon();
        salon.setName(req.getName());
        salon.setAddress(req.getAddress());
        salon.setCity(req.getCity());
        salon.setEmail(req.getEmail());
        salon.setImages(req.getImages());
        salon.setPhoneNumber(req.getPhoneNumber());
        salon.setOwnerId(user.getId());
        salon.setOpeningTime(req.getOpeningTime());
        salon.setClosingTime(req.getClosingTime());
        return salonRepository.save(salon);
    }

    @Override
    public Salon updateSalon(SalonDTO salon, UserDTO user, Long salonId) throws Exception {
        Salon existingSalon = salonRepository.findById(salonId).orElseThrow(() -> new RuntimeException("Salon not found"));
        if(!existingSalon.getOwnerId().equals(user.getId())){
            throw new Exception("Unauthorized to update this salon");
        }
        if(existingSalon !=null){
            existingSalon.setName(salon.getName());
            existingSalon.setAddress(salon.getAddress());
            existingSalon.setCity(salon.getCity());
            existingSalon.setEmail(salon.getEmail());
            existingSalon.setImages(salon.getImages());
            existingSalon.setPhoneNumber(salon.getPhoneNumber());
            existingSalon.setOwnerId(user.getId());
            existingSalon.setOpeningTime(salon.getOpeningTime());
            existingSalon.setClosingTime(salon.getClosingTime());

            return salonRepository.save(existingSalon);

        }
        throw new Exception("Salon not exist");

    }

    @Override
    public List<Salon> getAllSalones() {
        return salonRepository.findAll();
    }

    @Override
    public Salon getSalonById(Long salonId) {
        return salonRepository.findById(salonId).orElseThrow(() -> new RuntimeException("Salon not found"));
    }

    @Override
    public Salon getSalonByUwnerId(Long ownerId) {
        return salonRepository.findByOwnerId(ownerId);
    }

    @Override
    public List<Salon> searchSalonByCity(String city) {
        return salonRepository.searchSalons(city);
    }
}
