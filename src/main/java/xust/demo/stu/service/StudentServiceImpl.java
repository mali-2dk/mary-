package xust.demo.stu.service;

import jakarta.servlet.http.HttpServletRequest;
import xust.demo.Result;
import xust.demo.stu.dao.StudentDao;
import xust.demo.stu.dao.StudentDaoImpl;
import xust.demo.stu.domain.Student;

public class StudentServiceImpl implements StudentService {

    private StudentDao dao;

    public StudentServiceImpl() {
        dao = new StudentDaoImpl();
        dao.init();   // 确保表存在
    }

    @Override
    public Student toStudent(HttpServletRequest request) {
        if (request == null) return null;
        Student stu = new Student();
        // 学号
        String no = request.getParameter("no");
        if (no != null && !no.trim().isEmpty()) stu.setNo(no.trim());
        // 姓名
        String name = request.getParameter("name");
        if (name != null && !name.trim().isEmpty()) stu.setName(name.trim());
        // 性别
        String gender = request.getParameter("gender");
        if (gender != null && !gender.trim().isEmpty()) stu.setGender(gender.trim());
        // 年龄
        String ageStr = request.getParameter("age");
        if (ageStr != null && !ageStr.trim().isEmpty()) {
            try {
                stu.setAge(Integer.parseInt(ageStr.trim()));
            } catch (NumberFormatException e) {
                // 忽略，年龄不填则为 null
            }
        }
        // 系别
        String dept = request.getParameter("dept");
        if (dept != null && !dept.trim().isEmpty()) stu.setDept(dept.trim());
        return stu;
    }

    @Override
    public Result create(Student stu) {
        if (stu == null) {
            Result res = new Result(false);
            res.message = "学生对象为空";
            return res;
        }
        return dao.create(stu);
    }

    @Override
    public Result delete(String no) {
        return dao.delete(no);
    }

    @Override
    public Result update(Student stu) {
        if (stu == null || stu.getNo() == null) {
            Result res = new Result(false);
            res.message = "需要提供学号";
            return res;
        }
        return dao.update(stu);
    }

    @Override
    public Result get(String no) {
        return dao.get(no);
    }

    @Override
    public Result getAll() {
        return dao.getAll();
    }
}