package com.examly.springapp.service;

import org.springframework.security.core.userdetails.UserDetails;
import com.examly.springapp.exceptions.DuplicateUsernameException;
import com.examly.springapp.exceptions.InvalidUserCredintialsException;
import com.examly.springapp.exceptions.UnsufficientDataException;
import com.examly.springapp.model.LoginDTO;
import com.examly.springapp.model.User;
import com.examly.springapp.model.UserDTO;

import jakarta.validation.Valid;

public interface UserService {
    public User createUser(@Valid UserDTO user) throws UnsufficientDataException, DuplicateUsernameException;

    public UserDetails userLogin(LoginDTO loginDTO) throws InvalidUserCredintialsException, UnsufficientDataException;

    public long getUserId(String username);
}
