package com.student.entity;

import lombok.Data;

/**
 * 角色实体
 */
@Data
public class Role {
    private Integer roleId; // 角色ID
    private String roleName; // 角色名称
    private Integer roleStatus; // 角色状态（1启用，0禁用）
}