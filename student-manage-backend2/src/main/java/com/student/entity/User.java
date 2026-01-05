package com.student.entity;

import lombok.Data;

/**
 * 用户实体
 */
@Data
public class User {
    private Integer userId; // 用户ID
    private String username; // 用户名
    private String password; // 密码
    private Integer roleId; // 关联角色ID
    private Integer userStatus; // 用户状态（1启用，0禁用）
    private String roleName; // 非数据库字段，关联角色名称
}