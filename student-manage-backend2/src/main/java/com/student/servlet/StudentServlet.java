package com.student.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.student.entity.Student;
import com.student.service.StudentService;
import com.student.service.impl.StudentServiceImpl;
import com.student.util.Result;
import com.student.util.JsonUtil;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

/**
 * 学生管理Servlet
 */
public class StudentServlet extends HttpServlet {
    private StudentService studentService = new StudentServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        Result<?> result;

        if ("/list".equals(pathInfo)) {
            // 查询所有学生（关联专业）
            List<Student> studentList = studentService.listStudentWithMajor();
            result = Result.success(studentList);
        } else if (pathInfo != null && pathInfo.startsWith("/")) {
            // 根据ID查询
            String stuId = pathInfo.substring(1);
            Student student = studentService.getStudentById(stuId);
            result = Result.success(student);
        } else {
            result = Result.fail("请求路径错误");
        }

        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 新增学生
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        Student student = objectMapper.readValue(sb.toString(), Student.class);

        boolean success = studentService.addStudent(student);
        Result<?> result = success ? Result.success() : Result.fail("新增学生失败");
        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 修改学生
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        Student student = objectMapper.readValue(sb.toString(), Student.class);

        boolean success = studentService.updateStudent(student);
        Result<?> result = success ? Result.success() : Result.fail("修改学生失败");
        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 删除学生
        String pathInfo = req.getPathInfo();
        Result<?> result;
        if (pathInfo != null && pathInfo.startsWith("/")) {
            String stuId = pathInfo.substring(1);
            boolean success = studentService.deleteStudent(stuId);
            result = success ? Result.success() : Result.fail("删除学生失败");
        } else {
            result = Result.fail("请求路径错误");
        }
        resp.getWriter().write(JsonUtil.toJson(result));
    }
}