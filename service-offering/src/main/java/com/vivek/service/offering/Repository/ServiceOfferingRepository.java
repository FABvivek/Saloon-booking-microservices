package com.vivek.service.offering.Repository;

import com.vivek.service.offering.modal.ServiceOffering;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Set;

public interface ServiceOfferingRepository extends JpaRepository<ServiceOffering,Long> {
    Set<ServiceOffering> findBySalonId(Long SalonId);
}
