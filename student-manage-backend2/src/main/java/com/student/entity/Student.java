package com.student.entity;

import lombok.Data;

/**
 * 学生实体
 */
@Data
public class Student {
    private String stuId; // 学号（主键）
    private String stuName; // 姓名
    private String gender; // 性别
    private Integer majorId; // 关联专业ID
    private String remark; // 备注
    private String majorName; // 非数据库字段，关联专业名称
}