package com.vivek.Salon.Booking.System.Service.imp;

import com.vivek.Salon.Booking.System.Exception.UserException;
import com.vivek.Salon.Booking.System.Modal.User;
import com.vivek.Salon.Booking.System.Repository.UserRepository;
import com.vivek.Salon.Booking.System.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private  final UserRepository userRepository;
    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) throws UserException {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            return user.get();
        }
        throw new UserException("User not found");

    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(Long id, User updatedUser) throws UserException {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isEmpty()) {
            throw new UserException("User not found");
        }
        User existinguser = userOptional.get();
        existinguser.setFullName(updatedUser.getFullName());
        existinguser.setEmail(updatedUser.getEmail());
        existinguser.setPhone(updatedUser.getPhone());
        existinguser.setRole(updatedUser.getRole());
        existinguser.setPassword(updatedUser.getPassword());

        return  userRepository.save(existinguser);

    }

    @Override
    public void deleteUser(Long id) throws UserException {
        Optional<User> user = userRepository.findById(id);
        if(user.isEmpty()){
            throw new UserException("User not found");
        }
        userRepository.deleteById(id);
    }
}
