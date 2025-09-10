package com.examly.springapp.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.examly.springapp.config.JwtUtils;
import com.examly.springapp.exceptions.DuplicateUsernameException;
import com.examly.springapp.exceptions.InvalidUserCredintialsException;
import com.examly.springapp.exceptions.UnsufficientDataException;
import com.examly.springapp.model.ApiResponse;
import com.examly.springapp.model.LoginDTO;
import com.examly.springapp.model.User;
import com.examly.springapp.model.UserDTO;
import com.examly.springapp.service.UserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    UserService userService;
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<User> createUser(@Valid @RequestBody UserDTO user)
            throws UnsufficientDataException, DuplicateUsernameException {
        User registerUser = userService.createUser(user);
        logger.info("Registration done Successfully!");
        return ResponseEntity.status(HttpStatus.CREATED).body(registerUser);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> loginUser(@Validated @RequestBody LoginDTO loginDTO)
            throws InvalidUserCredintialsException, UnsufficientDataException {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDTO.getUsername(), loginDTO.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwtToken = jwtUtils.generateToken(authentication);
        String role = jwtUtils.extractRole(jwtToken);
        ApiResponse response = new ApiResponse();
        response.setToken(jwtToken);
        response.setUsername(loginDTO.getUsername());
        response.setUserRole(role.split("_")[1]);
        logger.info("Login done Successfully!");
        return ResponseEntity.status(HttpStatus.OK).body(response);

    }

    @GetMapping("userId/{username}")
    public ResponseEntity<Long> getUserId(@PathVariable String username) {
        long id = userService.getUserId(username);
        return ResponseEntity.status(HttpStatus.OK).body(id);
    }

}
