package com.student.mapper;

import com.student.entity.Major;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 专业Mapper接口
 */
public interface MajorMapper {
    // 查询所有专业
    List<Major> listAll();

    // 新增专业
    int insert(Major major);

    // 修改专业
    int update(Major major);

    // 删除专业
    int deleteById(@Param("majorId") Integer majorId);

    // 根据ID查询
    Major selectById(@Param("majorId") Integer majorId);
}