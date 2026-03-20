package com.craft.service;

import com.craft.entity.User;

public interface UserService {
    // 用户登录
    User login(String username, String password);

    // 用户注册
    boolean register(User user);

    // 检查用户名是否存在
    boolean isUsernameExists(String username);

    // 检查手机号是否存在
    boolean isPhoneExists(String phone);
}