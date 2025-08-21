package com.example.admin.repository;

//import com.ids.kgbs_commons.dto.UserDTO;
import com.ids.kgbs_commons.entities.DTO.UserDTO;
import com.ids.kgbs_commons.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {
    // Constructor query (maps entity -> DTO)
    @Query("SELECT new com.ids.kgbs_commons.entities.DTO.UserDTO(u.id, u.name, u.status, u.location.id) FROM User u")
    List<UserDTO> findAllUsersAsDTO();
}
