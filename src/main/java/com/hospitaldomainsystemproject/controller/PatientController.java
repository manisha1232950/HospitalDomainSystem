package com.hospitaldomainsystemproject.controller;

import com.hospitaldomainsystemproject.payload.UserDto;
import com.hospitaldomainsystemproject.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/patient")
public class PatientController {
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
}
//===================================================