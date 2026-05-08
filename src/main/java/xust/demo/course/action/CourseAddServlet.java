package xust.demo.course.action;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import xust.demo.Result;
import xust.demo.course.domain.Course;
import xust.demo.course.service.CourseService;
import xust.demo.course.service.CourseServiceImpl;

@WebServlet("/demo/Course/Add")
public class CourseAddServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private CourseService service = new CourseServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Course course = service.toCourse(req);
        Result result = service.create(course);
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("application/json");
        String json = String.format("{\"code\":%d,\"message\":\"%s\",\"data\":%s}",
                result.code,
                result.message == null ? "" : result.message,
                result.data == null ? "null" : result.data.toString());
        resp.getWriter().write(json);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doPost(req, resp);
    }
}