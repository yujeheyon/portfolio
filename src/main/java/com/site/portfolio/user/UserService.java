package com.site.portfolio.user;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.site.portfolio.DataNotFoundException;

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

    public ProductUser getUser(String username)
    {
        Optional<ProductUser> productUser = this.userRepository.findByUsername(username);
        if(productUser.isPresent())
        {
            return productUser.get();
        }else
        {
            throw new DataNotFoundException("siteuser not found");
        }
    }
}
