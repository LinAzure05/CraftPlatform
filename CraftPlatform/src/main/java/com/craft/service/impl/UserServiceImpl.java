package com.craft.service.impl;

import com.craft.entity.User;
import com.craft.mapper.UserMapper;
import com.craft.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(String username, String password) {
        return userMapper.findByUsernameAndPassword(username, password);
    }

    @Override
    public boolean register(User user) {
        // 检查用户名是否已存在
        if (userMapper.checkUsernameExists(user.getUsername()) > 0) {
            return false;
        }
        // 检查手机号是否已存在
        if (user.getPhone() != null && userMapper.checkPhoneExists(user.getPhone()) > 0) {
            return false;
        }
        // 默认角色为消费者
        if (user.getRole() == null) {
            user.setRole("consumer");
        }
        return userMapper.insert(user) > 0;
    }

    @Override
    public boolean isUsernameExists(String username) {
        return userMapper.checkUsernameExists(username) > 0;
    }

    @Override
    public boolean isPhoneExists(String phone) {
        return userMapper.checkPhoneExists(phone) > 0;
    }
}