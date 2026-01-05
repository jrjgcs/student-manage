package com.student.service.impl;

import com.student.entity.Student;
import com.student.mapper.StudentMapper;
import com.student.service.StudentService;
import com.student.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class StudentServiceImpl implements StudentService {
    @Override
    public List<Student> listStudentWithMajor() {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            StudentMapper mapper = session.getMapper(StudentMapper.class);
            return mapper.listStudentWithMajor();
        }
    }

    @Override
    public boolean addStudent(Student student) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            StudentMapper mapper = session.getMapper(StudentMapper.class);
            return mapper.insert(student) > 0;
        }
    }

    @Override
    public boolean updateStudent(Student student) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            StudentMapper mapper = session.getMapper(StudentMapper.class);
            return mapper.update(student) > 0;
        }
    }

    @Override
    public boolean deleteStudent(String stuId) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            StudentMapper mapper = session.getMapper(StudentMapper.class);
            return mapper.deleteById(stuId) > 0;
        }
    }

    @Override
    public Student getStudentById(String stuId) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            StudentMapper mapper = session.getMapper(StudentMapper.class);
            return mapper.selectById(stuId);
        }
    }
}