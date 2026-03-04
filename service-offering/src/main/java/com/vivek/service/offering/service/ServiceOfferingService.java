package com.vivek.service.offering.service;

import com.vivek.service.offering.dto.CategoryDTO;
import com.vivek.service.offering.dto.SalonDTO;
import com.vivek.service.offering.dto.ServiceDTO;
import com.vivek.service.offering.modal.ServiceOffering;

import java.util.List;
import java.util.Set;

public interface ServiceOfferingService {

    ServiceOffering createService(SalonDTO salonDTO,
                                  ServiceDTO serviceDTO,
                                  CategoryDTO categoryDTO);

    ServiceOffering updateService(Long serviceId,ServiceOffering service) throws Exception;

    Set<ServiceOffering> getAllServiceBySalonId(Long SalonId,Long categoryId);

    Set<ServiceOffering> getAllServicesByIds(Set<Long> ids);

    ServiceOffering getServiceById(Long id) throws Exception;




}
