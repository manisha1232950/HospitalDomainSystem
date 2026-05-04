package com.hospitaldomainsystemproject.controller;


import com.hospitaldomainsystemproject.payload.ApiResponse;
import com.hospitaldomainsystemproject.payload.UserDto;
import com.hospitaldomainsystemproject.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;
    //==================================================================================================
    //1.POST - Create user
    @PostMapping("/register")
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto)
    {
        UserDto createUserDto = this.userService.createUser(userDto);
        return new ResponseEntity<>(createUserDto, HttpStatus.CREATED );

    }
//==========================================================================================================
//2.Put - update user
@PutMapping("/update/{userId}")
public ResponseEntity<ApiResponse> updateUser(
        @RequestBody UserDto userDto,
        @PathVariable Long userId) {

    UserDto updatedUser = this.userService.updateUser(userDto, userId);

   ApiResponse response = new ApiResponse(
            "User updated successfully",
            true,
            updatedUser
          );

    return new ResponseEntity<>(response, HttpStatus.OK);
}
//======================================================================================================
//GET user get for single user

    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long userId) {

        UserDto userDto = this.userService.getUserById(userId);

        return ResponseEntity.ok(userDto);
    }

    //==================================================================================================

    //GET user get for multiple user
    @GetMapping("/list")
    public ResponseEntity<List<UserDto>> getAllUsers() {

        List<UserDto> users = this.userService.getAllUsers();

        return ResponseEntity.ok(users);
    }
    //==================================================================================================
    //3.DELETE -delete user
    @DeleteMapping("/delete/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable Long userId) {

        this.userService.deleteUser(userId);

        return ResponseEntity.ok("User deleted successfully");
    }
}