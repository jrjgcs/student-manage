package com.student.util;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * JSON工具类：对象转JSON字符串
 */
public class JsonUtil {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * 对象转JSON字符串
     */
    public static String toJson(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("JSON序列化失败", e);
        }
    }
}