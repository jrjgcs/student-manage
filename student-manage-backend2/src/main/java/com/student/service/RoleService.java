package com.student.service;

import com.student.entity.Role;

import java.util.List;

public interface RoleService {
    List<Role> listAll();
    boolean addRole(Role role);
    boolean updateRole(Role role);
    boolean deleteRole(Integer roleId);
    Role getRoleById(Integer roleId);
}