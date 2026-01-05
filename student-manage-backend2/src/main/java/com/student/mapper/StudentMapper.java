package com.student.mapper;

import com.student.entity.Student;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 学生Mapper接口
 */
public interface StudentMapper {
    // 查询所有学生（关联专业）
    List<Student> listStudentWithMajor();

    // 新增学生
    int insert(Student student);

    // 修改学生
    int update(Student student);

    // 删除学生
    int deleteById(@Param("stuId") String stuId);

    // 根据ID查询
    Student selectById(@Param("stuId") String stuId);
}