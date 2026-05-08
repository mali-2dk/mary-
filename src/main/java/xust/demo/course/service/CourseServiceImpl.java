package xust.demo.course.service;

import jakarta.servlet.http.HttpServletRequest;
import xust.demo.Result;
import xust.demo.course.dao.CourseDao;
import xust.demo.course.dao.CourseDaoImpl;
import xust.demo.course.domain.Course;

public class CourseServiceImpl implements CourseService {

    private CourseDao dao;

    public CourseServiceImpl() {
        dao = new CourseDaoImpl();
        dao.init();   // 确保课程表存在
    }

    @Override
    public Course toCourse(HttpServletRequest request) {
        if (request == null) return null;
        Course course = new Course();
        String cno = request.getParameter("cno");
        if (cno != null && !cno.trim().isEmpty()) course.setCno(cno.trim());
        String cname = request.getParameter("cname");
        if (cname != null && !cname.trim().isEmpty()) course.setCname(cname.trim());
        String creditStr = request.getParameter("credit");
        if (creditStr != null && !creditStr.trim().isEmpty()) {
            try {
                course.setCredit(Double.parseDouble(creditStr.trim()));
            } catch (NumberFormatException e) { /* ignore */ }
        }
        String hoursStr = request.getParameter("hours");
        if (hoursStr != null && !hoursStr.trim().isEmpty()) {
            try {
                course.setHours(Integer.parseInt(hoursStr.trim()));
            } catch (NumberFormatException e) { /* ignore */ }
        }
        return course;
    }

    @Override
    public Result create(Course course) {
        if (course == null) {
            Result res = new Result(false);
            res.message = "课程对象为空";
            return res;
        }
        return dao.create(course);
    }

    @Override
    public Result delete(String cno) {
        return dao.delete(cno);
    }

    @Override
    public Result update(Course course) {
        if (course == null || course.getCno() == null) {
            Result res = new Result(false);
            res.message = "需要提供课程号";
            return res;
        }
        return dao.update(course);
    }

    @Override
    public Result get(String cno) {
        return dao.get(cno);
    }

    @Override
    public Result getAll() {
        return dao.getAll();
    }
}