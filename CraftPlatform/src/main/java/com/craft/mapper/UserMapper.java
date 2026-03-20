package com.craft.mapper;

import com.craft.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserMapper {
    // 根据用户名查询用户
    User findByUsername(@Param("username") String username);

    // 根据用户名和密码查询用户（登录验证）
    User findByUsernameAndPassword(@Param("username") String username,
                                   @Param("password") String password);

    // 插入用户（注册）
    int insert(User user);

    // 检查用户名是否存在
    int checkUsernameExists(@Param("username") String username);

    // 检查手机号是否存在
    int checkPhoneExists(@Param("phone") String phone);
}