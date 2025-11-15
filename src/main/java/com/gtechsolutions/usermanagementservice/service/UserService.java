package com.gtechsolutions.usermanagementservice.service;



import com.gtechsolutions.usermanagementservice.dtos.UserDTO;

import java.util.List;
import java.util.Optional;

public interface UserService {
    Optional<UserDTO> createUser(UserDTO userDTO);
    Optional<UserDTO> updateUser(String userId, UserDTO userDTO);
    Optional<UserDTO> fetchUser(String userId);
    List<UserDTO> fetchUsers();
    void deleteUser(String userId);
}
