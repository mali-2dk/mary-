package xust.demo.stu.action;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import xust.demo.Result;
import xust.demo.stu.domain.Student;
import xust.demo.stu.service.StudentService;
import xust.demo.stu.service.StudentServiceImpl;

@WebServlet("/demo/Student/Add")
public class StudentAddServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentService service = new StudentServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // 设置请求编码，防止中文乱码
        req.setCharacterEncoding("UTF-8");
        // 从请求中构建 Student 对象
        Student stu = service.toStudent(req);
        // 调用 service 创建学生
        Result result = service.create(stu);
        // 返回 JSON 格式响应
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json");
        // 注意：data 可能是数字或对象，为了简单，全部转为字符串输出
        String json = String.format("{\"code\":%d,\"message\":\"%s\",\"data\":%s}",
                result.code,
                result.message == null ? "" : result.message,
                result.data == null ? "null" : result.data.toString());
        resp.getWriter().write(json);
    }

    // 为了方便测试，GET 也转发到 POST 逻辑（可选）
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doPost(req, resp);
    }
}