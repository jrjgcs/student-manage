package com.student.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.student.entity.User;
import com.student.service.UserService;
import com.student.service.impl.UserServiceImpl;
import com.student.util.Result;
import com.student.util.JsonUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Map;

/**
 * 登录接口Servlet
 */
public class LoginServlet extends HttpServlet {
    private UserService userService = new UserServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 读取请求体（JSON格式）
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        // 解析JSON为Map
        Map<String, String> params = objectMapper.readValue(sb.toString(), Map.class);
        String username = params.get("username");
        String password = params.get("password");

        // 登录校验
        User user = userService.login(username, password);
        Result<User> result;
        if (user != null) {
            result = Result.success(user);
        } else {
            result = Result.fail("用户名或密码错误");
        }

        // 返回JSON结果
        resp.getWriter().write(JsonUtil.toJson(result));
    }
}