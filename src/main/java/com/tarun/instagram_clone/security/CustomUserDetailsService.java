package com.tarun.instagram_clone.security;

import com.tarun.instagram_clone.dto.response.UserResponse;
import com.tarun.instagram_clone.entities.User;
import com.tarun.instagram_clone.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {
        User user = userRepository.findByUname(usernameOrEmail)
                .or(() -> userRepository.findByUemail(usernameOrEmail))
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found: " + usernameOrEmail));
        return UserPrincipal.of(user);
    }
}
