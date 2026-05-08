package xust.demo;

public class Result {
    public int code;       // 0:成功, 其他:失败
    public String message; // 提示信息
    public Object data;    // 返回的数据（可以是单个对象或集合）

    public Result() {}

    public Result(Boolean success) {
        this.code = success ? 0 : 1;
    }
}