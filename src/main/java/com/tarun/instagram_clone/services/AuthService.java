package com.tarun.instagram_clone.services;

import com.tarun.instagram_clone.dto.request.LoginRequest;
import com.tarun.instagram_clone.dto.request.SignupRequest;
import com.tarun.instagram_clone.dto.response.AuthResponse;
import com.tarun.instagram_clone.entities.User;
import com.tarun.instagram_clone.exception.ConflictException;
import com.tarun.instagram_clone.repository.UserRepository;
import com.tarun.instagram_clone.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtUtils jwtUtils;

    // ── Signup ────────────────────────────────────────────────────────────
    @Transactional
    public AuthResponse signup(SignupRequest request) {
        if (userRepository.existsByUname(request.getUname())) {
            throw new ConflictException("Username '" + request.getUname() + "' is already taken");
        }
        if (userRepository.existsByUemail(request.getUemail())) {
            throw new ConflictException("Email '" + request.getUemail() + "' is already registered");
        }

        User user = User.builder()
                .uname(request.getUname())
                .uemail(request.getUemail())
                .uPass(passwordEncoder.encode(request.getUPass()))
                .build();

        userRepository.save(user);

        String token = jwtUtils.generateToken(user.getUname());
        return buildAuthResponse(user, token);
    }

    // ── Login ─────────────────────────────────────────────────────────────
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsernameOrEmail(),
                        request.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Resolve the user entity to include uid / email in the response
        User user = userRepository.findByUname(request.getUsernameOrEmail())
                .or(() -> userRepository.findByUemail(request.getUsernameOrEmail()))
                .orElseThrow();

        String token = jwtUtils.generateToken(user.getUname());
        return buildAuthResponse(user, token);
    }

    // ── Helper ────────────────────────────────────────────────────────────
    private AuthResponse buildAuthResponse(User user, String token) {
        return AuthResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .uid(user.getUid())
                .uname(user.getUname())
                .uemail(user.getUemail())
                .build();
    }
}
