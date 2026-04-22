package com.hospitaldomainsystemproject.serviceimpl;

import com.hospitaldomainsystemproject.model.Users;
import com.hospitaldomainsystemproject.payload.UserDto;
import com.hospitaldomainsystemproject.repository.UserRepository;
import com.hospitaldomainsystemproject.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
        Users user = this.modelMapper.map(userDto, Users.class);

        // Save to DB
        Users addedUser = this.userRepository.save(user);

        // Entity → DTO
        return this.modelMapper.map(addedUser, UserDto.class);
    }

    @Override
    public UserDto updateUser(UserDto user, Integer userId) {
        return null;
    }

    @Override
    public UserDto getUserById(Integer userId) {
        return null;
    }

    @Override
    public List<UserDto> getAllUsers() {
        return List.of();
    }

    @Override
    public void deleteUser(Integer userId) {

    }
}
