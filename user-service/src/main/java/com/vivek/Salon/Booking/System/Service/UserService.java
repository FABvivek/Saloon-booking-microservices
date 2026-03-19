package com.vivek.Salon.Booking.System.Service;

import com.vivek.Salon.Booking.System.Exception.UserException;
import com.vivek.Salon.Booking.System.Modal.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User getUserById(Long id) throws UserException;
    List<User> getAllUsers();
    User updateUser(Long id, User user) throws UserException;
    void deleteUser(Long id) throws UserException;
}
