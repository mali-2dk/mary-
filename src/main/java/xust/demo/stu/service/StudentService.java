package xust.demo.stu.service;

import jakarta.servlet.http.HttpServletRequest;
import xust.demo.Result;
import xust.demo.stu.domain.Student;

public interface StudentService {
    // 从 HttpServletRequest 提取表单参数构建 Student 对象
    Student toStudent(HttpServletRequest request);
    Result create(Student stu);
    Result delete(String no);
    Result update(Student stu);
    Result get(String no);
    Result getAll();
}