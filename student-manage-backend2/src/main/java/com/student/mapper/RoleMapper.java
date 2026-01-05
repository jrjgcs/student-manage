package com.student.mapper;

import com.student.entity.Role;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色Mapper接口
 */
public interface RoleMapper {
    // 查询所有角色
    List<Role> listAll();

    // 新增角色
    int insert(Role role);

    // 修改角色
    int update(Role role);

    // 删除角色
    int deleteById(@Param("roleId") Integer roleId);

    // 根据ID查询
    Role selectById(@Param("roleId") Integer roleId);
}