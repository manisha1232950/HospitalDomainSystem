
package com.hospitaldomainsystemproject.service;
import com.hospitaldomainsystemproject.payload.UserDto;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public interface UserService {

    UserDto createUser(UserDto user);
    UserDto updateUser(UserDto user, Long userId);
   UserDto getUserById(Long userId);
   List<UserDto> getAllUsers();
    void deleteUser(Long userId);
}

