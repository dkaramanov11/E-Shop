package com.eshop.backend.service.application.impl;

import com.eshop.backend.model.domain.User;
import com.eshop.backend.model.dto.CreateUserDto;
import com.eshop.backend.model.dto.DisplayUserDto;
import com.eshop.backend.model.dto.LoginUserDto;
import com.eshop.backend.model.enumerations.Role;
import com.eshop.backend.service.application.UserApplicationService;
import com.eshop.backend.service.domain.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserApplicationServiceImpl implements UserApplicationService {

    private final UserService userService;

    public UserApplicationServiceImpl(UserService userService) {
        this.userService = userService;
    }

    @Override
    public DisplayUserDto register(CreateUserDto createUserDto) {

        User user = userService.register(
                createUserDto.username(),
                createUserDto.password(),
                createUserDto.repeatPassword(),
                createUserDto.name(),
                createUserDto.surname(),
                Role.ROLE_USER
        );

        return DisplayUserDto.from(user);
    }

    @Override
    public DisplayUserDto login(LoginUserDto loginUserDto) {

        User user = userService.login(
                loginUserDto.username(),
                loginUserDto.password()
        );

        return DisplayUserDto.from(user);
    }
}