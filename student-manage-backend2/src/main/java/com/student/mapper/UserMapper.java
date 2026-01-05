package com.student.mapper;

import com.student.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户Mapper接口
 */
public interface UserMapper {
    // 登录：根据用户名查询
    User selectByUsername(@Param("username") String username);

    // 查询所有用户（关联角色）
    List<User> listUserWithRole();

    // 新增用户
    int insert(User user);

    // 修改用户
    int update(User user);

    // 删除用户
    int deleteById(@Param("userId") Integer userId);

    // 根据ID查询
    User selectById(@Param("userId") Integer userId);
}