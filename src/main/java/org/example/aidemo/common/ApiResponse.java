package org.example.aidemo.common;

/**
 * 统一响应体：所有接口都返回 code / message / data 三个字段
 */
public class ApiResponse<T> {
    private int code;
    private String message;
    private T data;

    public ApiResponse(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /** 成功且带数据 */
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(200, "OK", data);
    }

    /** 成功但没有数据（新增、修改、删除） */
    public static ApiResponse<Void> ok() {
        return new ApiResponse<>(200, "OK", null);
    }

    /** 失败 */
    public static <T> ApiResponse<T> error(int code, String message) {
        return new ApiResponse<>(code, message, null);
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public T getData() {
        return data;
    }
}
