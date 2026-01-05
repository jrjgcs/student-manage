package com.student.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.student.entity.User;
import com.student.service.UserService;
import com.student.service.impl.UserServiceImpl;
import com.student.util.Result;
import com.student.util.JsonUtil;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * 用户管理Servlet
 */
public class UserServlet extends HttpServlet {
    private UserService userService = new UserServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 获取请求路径（/api/user/list 或 /api/user/1）
        String pathInfo = req.getPathInfo();
        Result<?> result;

        if ("/list".equals(pathInfo)) {
            // 查询所有用户
            List<User> userList = userService.listUserWithRole();
            result = Result.success(userList);
        } else if (pathInfo != null && pathInfo.startsWith("/")) {
            // 根据ID查询（/api/user/1）
            String idStr = pathInfo.substring(1);
            try {
                Integer userId = Integer.parseInt(idStr);
                User user = userService.getUserById(userId);
                result = Result.success(user);
            } catch (NumberFormatException e) {
                result = Result.fail("参数格式错误");
            }
        } else {
            result = Result.fail("请求路径错误");
        }

        // 返回JSON
        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 新增用户
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        User user = objectMapper.readValue(sb.toString(), User.class);

        boolean success = userService.addUser(user);
        Result<?> result = success ? Result.success() : Result.fail("新增用户失败");
        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 修改用户
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        User user = objectMapper.readValue(sb.toString(), User.class);

        boolean success = userService.updateUser(user);
        Result<?> result = success ? Result.success() : Result.fail("修改用户失败");
        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 删除用户
        String pathInfo = req.getPathInfo();
        Result<?> result;
        if (pathInfo != null && pathInfo.startsWith("/")) {
            String idStr = pathInfo.substring(1);
            try {
                Integer userId = Integer.parseInt(idStr);
                boolean success = userService.deleteUser(userId);
                result = success ? Result.success() : Result.fail("删除用户失败");
            } catch (NumberFormatException e) {
                result = Result.fail("参数格式错误");
            }
        } else {
            result = Result.fail("请求路径错误");
        }
        resp.getWriter().write(JsonUtil.toJson(result));
    }
}