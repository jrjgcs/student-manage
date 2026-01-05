<template>
    <div style="background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
      <h3 style="margin-bottom: 20px; color: #333;">用户管理页面</h3>
      <!-- 用户列表表格 -->
      <el-table :data="userList" border style="width: 100%;" stripe>
        <el-table-column prop="id" label="用户ID" align="center" width="80" />
        <el-table-column prop="username" label="用户名" align="center" width="120" />
        <el-table-column prop="roleName" label="所属角色" align="center" width="120" />
        <el-table-column prop="createTime" label="创建时间" align="center" />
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
  // 导入Vue核心方法
  import { ref } from 'vue'
  
  // 模拟用户数据（后续替换为后端接口返回数据）
  const userList = ref([
    { id: 1, username: 'admin', roleName: '超级管理员', createTime: '2026-01-01 10:00:00' },
    { id: 2, username: 'teacher01', roleName: '普通管理员', createTime: '2026-01-02 14:30:00' },
    { id: 3, username: 'student01', roleName: '普通用户', createTime: '2026-01-03 09:15:00' }
  ])
  </script>