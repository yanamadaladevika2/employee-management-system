
package com.employee.management.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.employee.management.dto.RegisterRequest;
import com.employee.management.entity.User;
import com.employee.management.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import com.employee.management.dto.LoginRequest;
import com.employee.management.security.JwtService;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager, JwtService jwtService) {

	this.userRepository = userRepository;
	this.passwordEncoder = passwordEncoder;
	this.authenticationManager = authenticationManager;	
	this.jwtService = jwtService;
	}

    public User registerUser(RegisterRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());

        // Encrypt password
        user.setPassword(
                passwordEncoder.encode(request.getPassword()));

        // Default role
        user.setRole("ROLE_USER");

        return userRepository.save(user);
    }
    
    public String login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        return jwtService.generateToken(request.getUsername());
    }
    

	public User registerAdmin(String username, String email, String password) {
	
	    if (userRepository.existsByUsername(username)) {
	        throw new RuntimeException("Username already exists");
	    }
	
	    if (userRepository.existsByEmail(email)) {
	        throw new RuntimeException("Email already exists");
	    }
	
	    User admin = new User();
	
	    admin.setUsername(username);
	    admin.setEmail(email);
	    admin.setPassword(passwordEncoder.encode(password));
	    admin.setRole("ROLE_ADMIN");
	
	    return userRepository.save(admin);
	}

}
