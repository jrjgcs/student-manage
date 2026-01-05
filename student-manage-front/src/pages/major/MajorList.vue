<template>
    <!-- 页面容器：与其他管理页样式统一，保证视觉一致性 -->
    <div style="background: white; padding: 20px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
      <h3 style="margin-bottom: 20px; color: #333;">专业管理页面</h3>
      
      <!-- 专业列表表格：带边框、斑马纹，适配专业核心信息 -->
      <el-table :data="majorList" border style="width: 100%;" stripe>
        <el-table-column prop="id" label="专业ID" align="center" width="80" />
        <el-table-column prop="majorName" label="专业名称" align="center" width="150" />
        <el-table-column prop="collegeName" label="所属学院" align="center" width="150" />
        <el-table-column prop="majorDesc" label="专业描述" align="center" min-width="200" />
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
  // 导入Vue响应式方法
  import { ref } from 'vue'
  
  // 模拟专业数据（后续替换为后端接口返回的真实数据）
  const majorList = ref([
    { 
      id: 1, 
      majorName: '计算机科学与技术', 
      collegeName: '信息工程学院', 
      majorDesc: '培养计算机软硬件开发、系统设计的复合型人才', 
      createTime: '2026-01-01 14:00:00' 
    },
    { 
      id: 2, 
      majorName: '软件工程', 
      collegeName: '信息工程学院', 
      majorDesc: '聚焦软件设计、开发、测试与项目管理能力培养', 
      createTime: '2026-01-01 15:00:00' 
    },
    { 
      id: 3, 
      majorName: '人工智能', 
      collegeName: '信息工程学院', 
      majorDesc: '专注AI算法、机器学习、智能应用开发方向', 
      createTime: '2026-01-01 16:00:00' 
    },
    { 
      id: 4, 
      majorName: '数据科学与大数据技术', 
      collegeName: '信息工程学院', 
      majorDesc: '培养大数据分析、挖掘、可视化的专业人才', 
      createTime: '2026-01-01 17:00:00' 
    }
  ])
  </script>