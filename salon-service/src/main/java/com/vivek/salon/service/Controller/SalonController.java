package com.vivek.salon.service.Controller;

import com.vivek.salon.service.mapper.SalonMapper;
import com.vivek.salon.service.modal.Salon;
import com.vivek.salon.service.payload.dto.SalonDTO;
import com.vivek.salon.service.payload.dto.UserDTO;
import com.vivek.salon.service.service.SalonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salons")
@RequiredArgsConstructor
public class SalonController {
    private final SalonService salonService;

    @PostMapping
    public ResponseEntity<SalonDTO> createSalon(@RequestBody SalonDTO salonDTO) {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);
        Salon salon = salonService.createSalon(salonDTO,userDTO);
        SalonDTO responseDTO = SalonMapper.toDTO(salon);

        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{salonId}")
    public ResponseEntity<SalonDTO> updateSalon(
            @PathVariable Long salonId,
            @RequestBody SalonDTO salonDTO) throws Exception {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);
        Salon salon = salonService.updateSalon(salonDTO,userDTO,salonId);
        SalonDTO responseDTO = SalonMapper.toDTO(salon);

        return ResponseEntity.ok(responseDTO);
    }
    @GetMapping
    public ResponseEntity<List<SalonDTO>> getsalons() throws Exception {

        List<Salon> salons = salonService.getAllSalones();
        List<SalonDTO> salonDTOs = salons.stream().map(SalonMapper::toDTO).toList();
        return  ResponseEntity.ok(salonDTOs);
    }
    @GetMapping("/{salonId}")
    public ResponseEntity<SalonDTO> getSalonsById(
            @PathVariable Long salonId
    ) throws Exception {

        Salon salons = salonService.getSalonById(salonId);
        SalonDTO responseDTO = SalonMapper.toDTO(salons);
        return  ResponseEntity.ok(responseDTO);


    }
    @GetMapping("/search")
    public ResponseEntity<List<SalonDTO>> searchSalons(
            @RequestParam String city
    ) throws Exception {

        List<Salon> salons = salonService.searchSalonByCity(city);
        List<SalonDTO> salonDTOs = salons.stream().map(SalonMapper::toDTO).toList();
        return  ResponseEntity.ok(salonDTOs);
    }

    @GetMapping("/owner")
    public ResponseEntity<SalonDTO> getSalonByOwnerId(
            @RequestParam Long salonOwnerId
    ) throws Exception {
        UserDTO userDTO = new UserDTO();
        userDTO.setId(1L);
        Salon salons = salonService.getSalonByUwnerId(salonOwnerId);
        SalonDTO responseDTO = SalonMapper.toDTO(salons);
        return  ResponseEntity.ok(responseDTO);
    }
}
