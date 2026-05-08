package xust.demo.course.service;

import jakarta.servlet.http.HttpServletRequest;
import xust.demo.Result;
import xust.demo.course.domain.Course;

public interface CourseService {
    Course toCourse(HttpServletRequest request);  // 从请求参数构建 Course
    Result create(Course course);
    Result delete(String cno);
    Result update(Course course);
    Result get(String cno);
    Result getAll();
}