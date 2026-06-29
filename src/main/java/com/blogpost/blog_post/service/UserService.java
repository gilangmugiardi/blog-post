package com.blogpost.blog_post.service;

import com.blogpost.blog_post.dto.request.UserLoginRequest;
import com.blogpost.blog_post.dto.request.UserRegisterRequest;
import com.blogpost.blog_post.dto.response.UserResponse;
import com.blogpost.blog_post.entity.User;
import com.blogpost.blog_post.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final JwtEncoder jwtEncoder;

    @Autowired
    public UserService(UserRepository userRepository, JwtEncoder jwtEncoder) {
        this.userRepository = userRepository;
        this.jwtEncoder = jwtEncoder;
    }

    public UserResponse register(UserRegisterRequest userRegisterRequest) {
        User user = new User();
        user.setName(userRegisterRequest.getName());
        user.setEmail(userRegisterRequest.getEmail());
        user.setPassword("{bcrypt}" + new BCryptPasswordEncoder().encode(userRegisterRequest.getPassword()));
        user = userRepository.save(user);
        return new UserResponse(user);
    }

    public String login(UserLoginRequest userLoginRequest) {
        Optional<User> optionalUser = userRepository.findByEmail(userLoginRequest.getEmail());
        if (optionalUser.isEmpty()) {
            return null;
        }
        User user = optionalUser.get();
        boolean match = PasswordEncoderFactories.createDelegatingPasswordEncoder().matches(userLoginRequest.getPassword(), user.getPassword());
        if (!match) {
            return null;
        }
        Instant now = Instant.now();
        long expiry = 3600L;
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuedAt(now)
                .expiresAt(now.plusSeconds(expiry))
                .notBefore(now)
                .subject(user.getId().toString())
                .claim("scope", "posts")
                .build();
        return this.jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();
    }

}
