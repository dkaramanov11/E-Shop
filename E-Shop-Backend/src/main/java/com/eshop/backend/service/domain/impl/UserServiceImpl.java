package com.eshop.backend.service.domain.impl;

import com.eshop.backend.model.domain.User;
import com.eshop.backend.model.enumerations.Role;
import com.eshop.backend.model.exceptions.*;
import com.eshop.backend.repository.UserRepository;
import com.eshop.backend.service.domain.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User register(String username, String password, String repeatPassword,
                         String name, String surname, Role role) {

        if (username == null || username.isBlank()
                || password == null || password.isBlank()
                || repeatPassword == null || repeatPassword.isBlank()) {
            throw new InvalidArgumentsException();
        }

        if (!password.equals(repeatPassword)) {
            throw new PasswordsDoNotMatchException();
        }

        if (userRepository.findByUsername(username).isPresent()) {
            throw new UsernameAlreadyExistsException(username);
        }

        String encodedPassword = passwordEncoder.encode(password);

        User user = new User(username, encodedPassword, name, surname, role);
        return userRepository.save(user);
    }

    @Override
    public User login(String username, String password) {

        if (username == null || username.isBlank()
                || password == null || password.isBlank()) {
            throw new InvalidUserCredentialsException();
        }

        User user = userRepository.findByUsername(username)
                .orElseThrow(InvalidUsernameOrPasswordException::new);

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new InvalidUsernameOrPasswordException();
        }

        return user;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(username));
    }
}