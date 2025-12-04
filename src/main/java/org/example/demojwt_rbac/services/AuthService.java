package org.example.demojwt_rbac.services;

import org.example.demojwt_rbac.dtos.JwtResponse;
import org.example.demojwt_rbac.dtos.LoginRequest;
import org.example.demojwt_rbac.dtos.SignupRequest;
import org.example.demojwt_rbac.models.Role;
import org.example.demojwt_rbac.models.RoleType;
import org.example.demojwt_rbac.models.User;
import org.example.demojwt_rbac.repositories.RoleRepository;
import org.example.demojwt_rbac.repositories.UserRepository;
import org.example.demojwt_rbac.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.HashSet;
import java.util.Set;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider tokenProvider;

    public JwtResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);

        return new JwtResponse(jwt, loginRequest.getUsername());
    }

    public String signup(SignupRequest signupRequest) {
        if (userRepository.existsByUsername(signupRequest.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmail(signupRequest.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setUsername(signupRequest.getUsername());
        user.setEmail(signupRequest.getEmail());
        user.setFullName(signupRequest.getFullName());
        user.setPassword(passwordEncoder.encode(signupRequest.getPassword()));

        Set<Role> roles = new HashSet<>();

        if (signupRequest.getRoles() == null || signupRequest.getRoles().isEmpty()) {
            Role studentRole = roleRepository.findByName(RoleType.ROLE_STUDENT)
                    .orElseThrow(() -> new RuntimeException("Role not found"));
            roles.add(studentRole);
        } else {
            signupRequest.getRoles().forEach(roleName -> {
                Role role = roleRepository.findByName(RoleType.valueOf(roleName))
                        .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));
                roles.add(role);
            });
        }

        user.setRoles(roles);
        userRepository.save(user);

        return "User registered successfully";
    }
}
