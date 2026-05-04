package com.hospitaldomainsystemproject.serviceimpl;

import com.hospitaldomainsystemproject.exceptions.*;
import com.hospitaldomainsystemproject.model.User;
import com.hospitaldomainsystemproject.payload.UserDto;
import com.hospitaldomainsystemproject.repository.UserRepository;
import com.hospitaldomainsystemproject.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

@Autowired
private UserRepository userRepository;

@Autowired
private ModelMapper modelMapper;

    //========================================================================================
    //post method
    @Override
    public UserDto createUser(UserDto userDto) {

        // DTO → Entity
        User user = this.modelMapper.map(userDto, User.class);

        // Save to DB
        User addedUser = this.userRepository.save(user);

        // Entity → DTO
        return this.modelMapper.map(addedUser, UserDto.class);
    }
    //========================================================================================
    //Update method

    @Override
    public UserDto updateUser(UserDto userDto, Long userId) {

        // 1. Get existing user
        User user = this.userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        // Update fields manually (recommended for update)
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setContactNumber(userDto.getContactNumber());
        user.setPassword(userDto.getPassword());
        user.setRole(userDto.getRole());

        // Save updated user
        User updatedUser = this.userRepository.save(user);

        // 4. Convert Entity → DTO
        UserDto response = this.modelMapper.map(updatedUser, UserDto.class);

        return response;
    }
//========================================================================================
   //getUserById()
    @Override
    public UserDto getUserById(Long userId) {

        System.out.println("Before fetching user");

        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    System.out.println("🔥 Exception is throwing");
                    return new ResourceNotFoundException("User", "id", userId);
                });



        return this.modelMapper.map(user, UserDto.class);
    }//===========================================================================
    //get all user
//getAllUsers()
    @Override
    public List<UserDto> getAllUsers() {

        List<User> users = this.userRepository.findAll();

        List<UserDto> userDto = users.stream()
                .map(user -> this.modelMapper.map(user, UserDto.class))
                .collect(Collectors.toList());

        return userDto;
    }
    //========================================================================================
    //deleteUser()
    @Override

    public void deleteUser(Long userId) {

        User user = this.userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        this.userRepository.delete(user);
    }
}
