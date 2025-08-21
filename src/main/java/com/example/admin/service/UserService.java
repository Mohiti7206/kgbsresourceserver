package com.example.admin.service;

//import com.ids.kgbs_commons.dto.UserDTO;
import com.example.admin.repository.UserRepository;
import com.ids.kgbs_commons.entities.DTO.UserDTO;
import com.ids.kgbs_commons.entities.Location;
import com.ids.kgbs_commons.entities.User;
//import com.ids.kgbs_commons.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // GET all users as DTOs
    public List<UserDTO> getAllUsers() {
        return userRepository.findAllUsersAsDTO();
    }

    // CREATE user
    public UserDTO createUser(UserDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setStatus(dto.isStatus());
        user.setCreatedOn(LocalDateTime.now());

        if (dto.getLocationId() != null) {
            Location location = new Location();
            location.setId(dto.getLocationId());
            user.setLocation(location);
        }

        User saved = userRepository.save(user);
        return new UserDTO(saved.getId(), saved.getName(),
                saved.getEmail(),
                saved.isStatus(),
                saved.getLocation() != null ? saved.getLocation().getId() : null);
    }
}
