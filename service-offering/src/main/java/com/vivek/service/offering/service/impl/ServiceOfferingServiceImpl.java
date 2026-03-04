package com.vivek.service.offering.service.impl;

import com.vivek.service.offering.Repository.ServiceOfferingRepository;
import com.vivek.service.offering.dto.CategoryDTO;
import com.vivek.service.offering.dto.SalonDTO;
import com.vivek.service.offering.dto.ServiceDTO;
import com.vivek.service.offering.modal.ServiceOffering;
import com.vivek.service.offering.service.ServiceOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ServiceOfferingServiceImpl implements ServiceOfferingService {

    private final ServiceOfferingRepository serviceOfferingRepository;
    @Override
    public ServiceOffering createService(SalonDTO salonDTO, ServiceDTO serviceDTO, CategoryDTO categoryDTO) {
        ServiceOffering serviceOffering = new ServiceOffering();
        serviceOffering.setImage(serviceDTO.getImage());
        serviceOffering.setName(serviceDTO.getName());
        serviceOffering.setDescription(serviceDTO.getDescription());
        serviceOffering.setPrice(serviceDTO.getPrice());
        serviceOffering.setDuration(serviceDTO.getDuration());
        serviceOffering.setSalonId(salonDTO.getId());
        serviceOffering.setCategoryId(categoryDTO.getId());

        return serviceOfferingRepository.save(serviceOffering);
    }

    @Override
    public ServiceOffering updateService(Long serviceId, ServiceOffering service) throws Exception {
        ServiceOffering existingService = serviceOfferingRepository.findById(serviceId)
                .orElse(null);
        if(existingService ==null){
            throw new Exception("Service not found with id: " + serviceId);
        }
        existingService.setName(service.getName());
        existingService.setDescription(service.getDescription());
        existingService.setPrice(service.getPrice());
        existingService.setDuration(service.getDuration());
        existingService.setImage(service.getImage());
        return serviceOfferingRepository.save(existingService);

    }

    @Override
    public Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long categoryId) {
        Set<ServiceOffering> services = serviceOfferingRepository.findBySalonId(salonId);
        if(categoryId != null){
            services = services.stream().filter((service) -> service.getCategoryId() != null &&
                    service.getCategoryId()==categoryId).collect(java.util.stream.Collectors.toSet());
        }
        return services;
    }

    @Override
    public Set<ServiceOffering> getAllServicesByIds(Set<Long> ids) {
        List<ServiceOffering> services = serviceOfferingRepository.findAllById(ids);
        return new HashSet<>(services);
    }

    @Override
    public ServiceOffering getServiceById(Long id) throws Exception {
        ServiceOffering serviceOffering = serviceOfferingRepository.findById(id)
                .orElse(null);
        if(serviceOffering == null){
            throw new Exception("Service not found with id: " + id);
        }
        return serviceOffering;
    }
}
