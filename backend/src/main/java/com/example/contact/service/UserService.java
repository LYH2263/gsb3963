package com.example.contact.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.contact.entity.User;
import com.example.contact.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public boolean register(String username, String password) {
        if (userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUsername, username)) != null) {
            return false;
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        return userMapper.insert(user) > 0;
    }

    public User login(String username, String password) {
        log.info("Attempting login for user: {}", username);
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
        if (user == null) {
            log.warn("User not found: {}", username);
            return null;
        }
        boolean matches = passwordEncoder.matches(password, user.getPassword());
        log.info("Password match for {}: {}", username, matches);
        if (matches) {
            return user;
        }
        return null;
    }
}
