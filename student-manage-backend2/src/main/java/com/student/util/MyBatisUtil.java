package com.student.util;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * MyBatis工具类：获取SqlSessionFactory和SqlSession
 */
public class MyBatisUtil {
    private static SqlSessionFactory sqlSessionFactory;

    // 静态初始化SqlSessionFactory
    static {
        try {
            // 加载数据库配置
            Properties props = new Properties();
            props.load(Resources.getResourceAsStream("db.properties"));

            // 加载MyBatis配置并构建SqlSessionFactory
            String resource = "mybatis/mybatis-config.xml";
            InputStream inputStream = Resources.getResourceAsStream(resource);
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream, props);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("MyBatis初始化失败", e);
        }
    }

    /**
     * 获取SqlSession（自动提交事务）
     */
    public static SqlSession getSqlSession() {
        return sqlSessionFactory.openSession(true); // true=自动提交
    }

    /**
     * 获取SqlSessionFactory
     */
    public static SqlSessionFactory getSqlSessionFactory() {
        return sqlSessionFactory;
    }
}