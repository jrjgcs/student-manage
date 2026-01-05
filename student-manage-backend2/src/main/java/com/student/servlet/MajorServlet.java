package com.student.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.student.entity.Major;
import com.student.service.MajorService;
import com.student.service.impl.MajorServiceImpl;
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
 * 专业管理Servlet
 */
public class MajorServlet extends HttpServlet {
    private MajorService majorService = new MajorServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        Result<?> result;

        if ("/list".equals(pathInfo)) {
            // 查询所有专业
            List<Major> majorList = majorService.listAll();
            result = Result.success(majorList);
        } else if (pathInfo != null && pathInfo.startsWith("/")) {
            // 根据ID查询
            String idStr = pathInfo.substring(1);
            try {
                Integer majorId = Integer.parseInt(idStr);
                Major major = majorService.getMajorById(majorId);
                result = Result.success(major);
            } catch (NumberFormatException e) {
                result = Result.fail("参数格式错误");
            }
        } else {
            result = Result.fail("请求路径错误");
        }

        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 新增专业
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        Major major = objectMapper.readValue(sb.toString(), Major.class);

        boolean success = majorService.addMajor(major);
        Result<?> result = success ? Result.success() : Result.fail("新增专业失败");
        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 修改专业
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        Major major = objectMapper.readValue(sb.toString(), Major.class);

        boolean success = majorService.updateMajor(major);
        Result<?> result = success ? Result.success() : Result.fail("修改专业失败");
        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 删除专业
        String pathInfo = req.getPathInfo();
        Result<?> result;
        if (pathInfo != null && pathInfo.startsWith("/")) {
            String idStr = pathInfo.substring(1);
            try {
                Integer majorId = Integer.parseInt(idStr);
                boolean success = majorService.deleteMajor(majorId);
                result = success ? Result.success() : Result.fail("删除专业失败");
            } catch (NumberFormatException e) {
                result = Result.fail("参数格式错误");
            }
        } else {
            result = Result.fail("请求路径错误");
        }
        resp.getWriter().write(JsonUtil.toJson(result));
    }
}