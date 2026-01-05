package com.student.util;

import lombok.Data;

/**
 * 统一返回结果封装
 */
@Data
public class Result<T> {
    // 响应码：200成功，500失败，401未登录，403无权限
    private Integer code;
    // 响应信息
    private String msg;
    // 响应数据
    private T data;

    // 成功（无数据）
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null);
    }

    // 成功（有数据）
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    // 失败
    public static <T> Result<T> fail(String msg) {
        return new Result<>(500, msg, null);
    }

    // 未登录
    public static <T> Result<T> unLogin() {
        return new Result<>(401, "未登录", null);
    }

    // 无权限
    public static <T> Result<T> noAuth() {
        return new Result<>(403, "无权限", null);
    }

    public Result() {}

    public Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }
}