package com.student.service;

import com.student.entity.User;

import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService {
    // 登录校验
    User login(String username, String password);

    // 查询所有用户（关联角色）
    List<User> listUserWithRole();

    // 新增用户
    boolean addUser(User user);

    // 修改用户
    boolean updateUser(User user);

    // 删除用户
    boolean deleteUser(Integer userId);

    // 根据ID查询
    User getUserById(Integer userId);
}