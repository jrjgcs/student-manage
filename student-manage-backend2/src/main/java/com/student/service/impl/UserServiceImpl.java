package com.student.service.impl;

import com.student.entity.User;
import com.student.mapper.UserMapper;
import com.student.service.UserService;
import com.student.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * 用户服务实现
 */
public class UserServiceImpl implements UserService {

    @Override
    public User login(String username, String password) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            User user = mapper.selectByUsername(username);
            // 简单密码校验（实际项目需加密）
            if (user != null && password.equals(user.getPassword())) {
                return user;
            }
            return null;
        }
    }

    @Override
    public List<User> listUserWithRole() {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            return mapper.listUserWithRole();
        }
    }

    @Override
    public boolean addUser(User user) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            return mapper.insert(user) > 0;
        }
    }

    @Override
    public boolean updateUser(User user) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            return mapper.update(user) > 0;
        }
    }

    @Override
    public boolean deleteUser(Integer userId) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            return mapper.deleteById(userId) > 0;
        }
    }

    @Override
    public User getUserById(Integer userId) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            return mapper.selectById(userId);
        }
    }
}