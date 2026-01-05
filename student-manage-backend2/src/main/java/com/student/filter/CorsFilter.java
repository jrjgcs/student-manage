package com.student.filter;

import javax.servlet.*;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 跨域过滤器：允许前端跨域请求
 */
public class CorsFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletResponse res = (HttpServletResponse) response;
        // 允许所有前端域名访问（开发环境）
        res.setHeader("Access-Control-Allow-Origin", "http://localhost:5173");
        // 允许的请求方法
        res.setHeader("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
        // 允许的请求头
        res.setHeader("Access-Control-Allow-Headers", "Content-Type");
        // 允许携带Cookie
        res.setHeader("Access-Control-Allow-Credentials", "true");
        // 放行
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}