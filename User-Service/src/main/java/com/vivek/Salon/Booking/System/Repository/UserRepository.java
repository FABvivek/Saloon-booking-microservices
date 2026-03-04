package com.vivek.Salon.Booking.System.Repository;

import com.vivek.Salon.Booking.System.Modal.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
