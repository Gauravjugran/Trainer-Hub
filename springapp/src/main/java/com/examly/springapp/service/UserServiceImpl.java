package com.examly.springapp.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import com.examly.springapp.config.MyUserDetailsService;
import com.examly.springapp.exceptions.DuplicateUsernameException;
import com.examly.springapp.exceptions.InvalidUserCredintialsException;
import com.examly.springapp.exceptions.UnsufficientDataException;
import com.examly.springapp.model.LoginDTO;
import com.examly.springapp.model.User;
import com.examly.springapp.model.UserDTO;
import com.examly.springapp.repository.UserRepo;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UserServiceImpl implements UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
    @Autowired
    UserRepo userRepo;
    @Autowired
    MyUserDetailsService myUserDetailsService;
    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public User createUser(UserDTO userDTO) throws UnsufficientDataException, DuplicateUsernameException {
        if (userDTO == null)
            throw new UnsufficientDataException("Please provide user object");
        User existUser = userRepo.findByUsername(userDTO.getUsername());
        if (existUser != null)
            throw new DuplicateUsernameException("User already exists");
        User user = new User();
        user.setEmail(userDTO.getEmail());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setUsername(userDTO.getUsername());
        user.setMobileNumber(userDTO.getMobileNumber());
        user.setUserRole(userDTO.getUserRole());
        userRepo.save(user);
        return user;
    }

    @Override
    public UserDetails userLogin(LoginDTO loginDTO) throws InvalidUserCredintialsException, UnsufficientDataException {
        logger.info("User Login");
        if (loginDTO == null) {
            logger.error("Data is insufficient");
            throw new UnsufficientDataException("Please provide login details");
        }
        User user = userRepo.loginUser(loginDTO.getUsername(), loginDTO.getPassword());
        if (user == null) {
            logger.error("Invalid User Credentials");
            throw new InvalidUserCredintialsException("Please enter a valid credentials");
        }
        return myUserDetailsService.loadUserByUsername(loginDTO.getUsername());
    }

    @Override
    public long getUserId(String username) {
        long userId = userRepo.findUserIDByUsername(username);
        return userId;
    }

}