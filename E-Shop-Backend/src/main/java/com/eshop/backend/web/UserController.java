package com.eshop.backend.web;

import com.eshop.backend.model.dto.CreateUserDto;
import com.eshop.backend.model.dto.DisplayUserDto;
import com.eshop.backend.model.dto.LoginUserDto;
import com.eshop.backend.service.application.UserApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserApplicationService userApplicationService;

    public UserController(UserApplicationService userApplicationService) {
        this.userApplicationService = userApplicationService;
    }

    @PostMapping("/register")
    public ResponseEntity<DisplayUserDto> register(
            @RequestBody CreateUserDto createUserDto) {

        return ResponseEntity.ok(
                userApplicationService.register(createUserDto)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<DisplayUserDto> login(
            @RequestBody LoginUserDto loginUserDto) {

        return ResponseEntity.ok(
                userApplicationService.login(loginUserDto)
        );
    }
}