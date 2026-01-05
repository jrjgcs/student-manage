package com.student.service;

import com.student.entity.Major;

import java.util.List;

public interface MajorService {
    List<Major> listAll();
    boolean addMajor(Major major);
    boolean updateMajor(Major major);
    boolean deleteMajor(Integer majorId);
    Major getMajorById(Integer majorId);
}