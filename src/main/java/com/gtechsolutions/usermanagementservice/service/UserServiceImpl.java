package com.gtechsolutions.usermanagementservice.service;
import com.gtechsolutions.usermanagementservice.dtos.AddressDTO;
import com.gtechsolutions.usermanagementservice.dtos.UserDTO;
import com.gtechsolutions.usermanagementservice.entity.Address;
import com.gtechsolutions.usermanagementservice.entity.User;
import com.gtechsolutions.usermanagementservice.repository.AddressRepository;
import com.gtechsolutions.usermanagementservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;

    @Override
    public Optional<UserDTO> createUser(UserDTO userDTO) {

        return Optional.ofNullable(userDTO)
                .map(dto -> {
                    User user = new User();
                    BeanUtils.copyProperties(dto, user, "address");
                    if (dto.getAddress() != null) {
                        Address address = new Address();
                        BeanUtils.copyProperties(dto.getAddress(), address);
                        Address savedAddress = addressRepository.save(address);
                        user.setAddress(savedAddress);
                    }
                    return user;
                })
                .map(userRepository::save)
                .map(savedUser -> {
                    UserDTO savedDto = new UserDTO();
                    BeanUtils.copyProperties(savedUser, savedDto, "address");
                    if (savedUser.getAddress() != null) {
                        AddressDTO addressDTO = new AddressDTO();
                        BeanUtils.copyProperties(savedUser.getAddress(), addressDTO);
                        savedDto.setId(savedUser.getId());
                        addressDTO.setId(savedUser.getAddress().getId());
                        savedDto.setAddress(addressDTO);
                    }
                    return savedDto;
                });
    }


    @Override
    public Optional<UserDTO> updateUser(String userId, UserDTO userDTO) {
        return userRepository.findById(userId)
                .map(existingUser -> {
                    // Mise à jour des champs simples (on ignore id et address)
                    BeanUtils.copyProperties(userDTO, existingUser, "id", "address");

                    if (userDTO.getAddress() != null) {
                        Address address = Optional.ofNullable(existingUser.getAddress())
                                .orElse(new Address());
                        BeanUtils.copyProperties(userDTO.getAddress(), address, "id");
                        existingUser.setAddress(address);
                    }
                    return existingUser;
                })
                .map(userRepository::save)
                .map(updatedUser -> {
                    UserDTO updatedDto = new UserDTO();
                    BeanUtils.copyProperties(updatedUser, updatedDto, "address");

                    if (updatedUser.getAddress() != null) {
                        AddressDTO addressDTO = new AddressDTO();
                        BeanUtils.copyProperties(updatedUser.getAddress(), addressDTO);
                        updatedDto.setAddress(addressDTO);
                    }

                    return updatedDto;
                });
    }

    @Override
    public Optional<UserDTO> fetchUser(String userId) {
        return userRepository.findById(userId)
                .map(foundUser -> {
                    UserDTO userDTO = new UserDTO();
                    BeanUtils.copyProperties(foundUser, userDTO, "address");
                    if (foundUser.getAddress() != null) {
                        AddressDTO addressDTO = new AddressDTO();
                        BeanUtils.copyProperties(foundUser.getAddress(), addressDTO);
                        userDTO.setAddress(addressDTO);
                    }
                    return userDTO;
                });
    }

    @Override
    public List<UserDTO> fetchUsers() {
        return userRepository.findAll()
                .stream()
                .map(foundUser -> {
                    UserDTO userDTO = new UserDTO();
                    BeanUtils.copyProperties(foundUser, userDTO, "address");
                    if (foundUser.getAddress() != null) {
                        AddressDTO addressDTO = new AddressDTO();
                        BeanUtils.copyProperties(foundUser.getAddress(), addressDTO);
                        userDTO.setAddress(addressDTO);
                    }
                    return userDTO;
                })
                .toList();
    }

    @Override
    public void deleteUser(String userId) {
        userRepository.findById(userId)
                .ifPresent(userRepository::delete);
    }
}
