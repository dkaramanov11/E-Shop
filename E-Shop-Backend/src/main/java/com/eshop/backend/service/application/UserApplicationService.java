package com.eshop.backend.service.application;

import com.eshop.backend.model.dto.CreateUserDto;
import com.eshop.backend.model.dto.DisplayUserDto;
import com.eshop.backend.model.dto.LoginUserDto;

public interface UserApplicationService {

    DisplayUserDto register(CreateUserDto createUserDto);

    DisplayUserDto login(LoginUserDto loginUserDto);
}