<template>
    <!-- 页面容器：和用户管理页样式统一，保证视觉一致性 -->
    <div style="background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
      <h3 style="margin-bottom: 20px; color: #333;">学生管理页面</h3>
      
      <!-- 学生列表表格：带边框、斑马纹，列对应学生核心信息 -->
      <el-table :data="studentList" border style="width: 100%;" stripe>
        <el-table-column prop="id" label="学生ID" align="center" width="80" />
        <el-table-column prop="studentNo" label="学号" align="center" width="120" />
        <el-table-column prop="name" label="学生姓名" align="center" width="120" />
        <el-table-column prop="majorName" label="所属专业" align="center" width="150" />
        <el-table-column prop="grade" label="年级" align="center" width="100" />
        <el-table-column prop="className" label="班级" align="center" width="120" />
        <el-table-column prop="phone" label="联系电话" align="center" width="150" />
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
  
  // 模拟学生数据（后续替换为后端接口返回的真实数据）
  // 字段对应学生核心信息，和表格列的prop属性一一匹配
  const studentList = ref([
    { id: 1, studentNo: '2023001001', name: '张三', majorName: '计算机科学与技术', grade: '2023级', className: '计科1班', phone: '13800138000' },
    { id: 2, studentNo: '2023001002', name: '李四', majorName: '计算机科学与技术', grade: '2023级', className: '计科1班', phone: '13800138001' },
    { id: 3, studentNo: '2023002001', name: '王五', majorName: '软件工程', grade: '2023级', className: '软工2班', phone: '13800138002' },
    { id: 4, studentNo: '2022003001', name: '赵六', majorName: '人工智能', grade: '2022级', className: '智科3班', phone: '13800138003' }
  ])
  </script>