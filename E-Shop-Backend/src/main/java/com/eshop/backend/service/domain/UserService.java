package com.eshop.backend.service.domain;

import com.eshop.backend.model.domain.User;
import com.eshop.backend.model.enumerations.Role;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {

    User register(
            String username,
            String password,
            String repeatPassword,
            String name,
            String surname,
            Role role
    );

    User login(String username, String password);
}