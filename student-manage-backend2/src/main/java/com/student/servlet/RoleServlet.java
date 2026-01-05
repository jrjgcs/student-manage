package com.student.servlet;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.student.entity.Role;
import com.student.service.RoleService;
import com.student.service.impl.RoleServiceImpl;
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
 * 角色管理Servlet
 */
public class RoleServlet extends HttpServlet {
    private RoleService roleService = new RoleServiceImpl();
    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String pathInfo = req.getPathInfo();
        Result<?> result;

        if ("/list".equals(pathInfo)) {
            // 查询所有角色
            List<Role> roleList = roleService.listAll();
            result = Result.success(roleList);
        } else if (pathInfo != null && pathInfo.startsWith("/")) {
            // 根据ID查询
            String idStr = pathInfo.substring(1);
            try {
                Integer roleId = Integer.parseInt(idStr);
                Role role = roleService.getRoleById(roleId);
                result = Result.success(role);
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
        // 新增角色
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        Role role = objectMapper.readValue(sb.toString(), Role.class);

        boolean success = roleService.addRole(role);
        Result<?> result = success ? Result.success() : Result.fail("新增角色失败");
        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 修改角色
        BufferedReader reader = req.getReader();
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        Role role = objectMapper.readValue(sb.toString(), Role.class);

        boolean success = roleService.updateRole(role);
        Result<?> result = success ? Result.success() : Result.fail("修改角色失败");
        resp.getWriter().write(JsonUtil.toJson(result));
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 删除角色
        String pathInfo = req.getPathInfo();
        Result<?> result;
        if (pathInfo != null && pathInfo.startsWith("/")) {
            String idStr = pathInfo.substring(1);
            try {
                Integer roleId = Integer.parseInt(idStr);
                boolean success = roleService.deleteRole(roleId);
                result = success ? Result.success() : Result.fail("删除角色失败");
            } catch (NumberFormatException e) {
                result = Result.fail("参数格式错误");
            }
        } else {
            result = Result.fail("请求路径错误");
        }
        resp.getWriter().write(JsonUtil.toJson(result));
    }
}