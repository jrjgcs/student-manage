<template>
    <!-- 页面容器：和其他管理页样式统一，保证视觉一致性 -->
    <div style="background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
      <h3 style="margin-bottom: 20px; color: #333;">角色管理页面</h3>
      
      <!-- 角色列表表格：带边框、斑马纹，列对应角色核心信息 -->
      <el-table :data="roleList" border style="width: 100%;" stripe>
        <el-table-column prop="id" label="角色ID" align="center" width="80" />
        <el-table-column prop="roleName" label="角色名称" align="center" width="120" />
        <el-table-column prop="roleDesc" label="权限描述" align="center" min-width="200" />
        <el-table-column prop="createTime" label="创建时间" align="center" width="180" />
        <el-table-column label="操作" align="center" width="160">
          <template #default>
            <el-button type="primary" size="small" icon="Edit">编辑</el-button>
            <el-button type="danger" size="small" icon="Delete">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </template>
  
  <script setup>
  // 导入Vue的ref方法，用于定义响应式数据
  import { ref } from 'vue'
  
  // 模拟角色数据（后续替换为后端接口返回的真实数据）
  // 字段对应角色核心信息，和表格列的prop属性一一匹配
  const roleList = ref([
    { id: 1, roleName: '超级管理员', roleDesc: '拥有系统所有操作权限，可管理用户、角色、专业、学生', createTime: '2026-01-01 09:00:00' },
    { id: 2, roleName: '普通管理员', roleDesc: '拥有用户管理、学生管理权限，不可修改角色和专业', createTime: '2026-01-01 10:00:00' },
    { id: 3, roleName: '查看用户', roleDesc: '仅拥有查看所有数据的权限，不可进行新增、编辑、删除操作', createTime: '2026-01-01 11:00:00' }
  ])
  </script>