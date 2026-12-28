package com.site.portfolio.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserService 
{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public ProductUser create(String username, String email, String password)
    {
        ProductUser user = new ProductUser();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        this.userRepository.save(user);
        return user;
    }
}
