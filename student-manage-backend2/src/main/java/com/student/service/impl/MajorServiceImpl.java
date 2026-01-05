package com.student.service.impl;

import com.student.entity.Major;
import com.student.mapper.MajorMapper;
import com.student.service.MajorService;
import com.student.util.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class MajorServiceImpl implements MajorService {
    @Override
    public List<Major> listAll() {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            MajorMapper mapper = session.getMapper(MajorMapper.class);
            return mapper.listAll();
        }
    }

    @Override
    public boolean addMajor(Major major) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            MajorMapper mapper = session.getMapper(MajorMapper.class);
            return mapper.insert(major) > 0;
        }
    }

    @Override
    public boolean updateMajor(Major major) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            MajorMapper mapper = session.getMapper(MajorMapper.class);
            return mapper.update(major) > 0;
        }
    }

    @Override
    public boolean deleteMajor(Integer majorId) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            MajorMapper mapper = session.getMapper(MajorMapper.class);
            return mapper.deleteById(majorId) > 0;
        }
    }

    @Override
    public Major getMajorById(Integer majorId) {
        try (SqlSession session = MyBatisUtil.getSqlSession()) {
            MajorMapper mapper = session.getMapper(MajorMapper.class);
            return mapper.selectById(majorId);
        }
    }
}