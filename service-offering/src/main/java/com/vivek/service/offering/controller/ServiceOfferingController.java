package com.vivek.service.offering.controller;

import com.vivek.service.offering.modal.ServiceOffering;
import com.vivek.service.offering.service.ServiceOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/service-offering")
@RequiredArgsConstructor
public class ServiceOfferingController {

    private final ServiceOfferingService serviceOfferingService;

    @GetMapping("/salon/{salonId}")
    public ResponseEntity<Set<ServiceOffering>> getServiceBySalonId(@PathVariable Long salonId,
                                                                    @RequestParam(required = false) Long categoryId) throws Exception {
        Set<ServiceOffering> serviceOfferings = serviceOfferingService.getAllServiceBySalonId(salonId,categoryId);
        return ResponseEntity.ok(serviceOfferings);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceOffering> getServiceById(@PathVariable Long id) throws Exception {
        ServiceOffering serviceOfferings = serviceOfferingService.getServiceById(id);
        return ResponseEntity.ok(serviceOfferings);

    }

    @GetMapping("/list/{ids}")
    public ResponseEntity<Set<ServiceOffering>> getServiceById(@PathVariable Set<Long> ids
                                                                    ) throws Exception {
        Set<ServiceOffering> serviceOfferings = serviceOfferingService.getAllServicesByIds(ids);
        return ResponseEntity.ok(serviceOfferings);
    }





}
