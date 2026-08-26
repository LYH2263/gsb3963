package com.example.contact.controller;

import com.example.contact.common.Result;
import com.example.contact.entity.User;
import com.example.contact.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestBody User user) {
        User loginUser = userService.login(user.getUsername(), user.getPassword());
        if (loginUser != null) {
            loginUser.setPassword(null);
            return Result.success(loginUser);
        }
        return Result.error("用户名或密码错误");
    }

    @PostMapping("/register")
    public Result<Void> register(@RequestBody User user) {
        if (userService.register(user.getUsername(), user.getPassword())) {
            return Result.success();
        }
        return Result.error("用户名已存在或注册失败");
    }
}
