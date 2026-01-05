package com.student.service.impl;

import com.student.entity.Role;
import com.student.mapper.RoleMapper;
import com.student.service.RoleService;
import com.student.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class RoleServiceImpl implements RoleService {
    @Override
    public List<Role> listAll() {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            RoleMapper mapper = session.getMapper(RoleMapper.class);
            return mapper.listAll();
        }
    }

    @Override
    public boolean addRole(Role role) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            RoleMapper mapper = session.getMapper(RoleMapper.class);
            return mapper.insert(role) > 0;
        }
    }

    @Override
    public boolean updateRole(Role role) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            RoleMapper mapper = session.getMapper(RoleMapper.class);
            return mapper.update(role) > 0;
        }
    }

    @Override
    public boolean deleteRole(Integer roleId) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            RoleMapper mapper = session.getMapper(RoleMapper.class);
            return mapper.deleteById(roleId) > 0;
        }
    }

    @Override
    public Role getRoleById(Integer roleId) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            RoleMapper mapper = session.getMapper(RoleMapper.class);
            return mapper.selectById(roleId);
        }
    }
}