package com.eshop.backend.model.dto;

import com.eshop.backend.model.domain.User;
import com.eshop.backend.model.enumerations.Role;

public record CreateUserDto(
        String username,
        String password,
        String repeatPassword,
        String name,
        String surname
) {
    public User toUser(String encodedPassword) {
        return new User(username, encodedPassword, name, surname, Role.ROLE_USER);
    }
}
