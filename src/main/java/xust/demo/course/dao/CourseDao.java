package xust.demo.course.dao;

import xust.demo.Result;
import xust.demo.course.domain.Course;

public interface CourseDao {
    Result init();                // 初始化课程表
    Result create(Course course); // 增加课程
    Result delete(String cno);    // 删除课程（扩展）
    Result update(Course course); // 修改课程（扩展）
    Result get(String cno);       // 查询单个课程（扩展）
    Result getAll();              // 查询所有课程（扩展）
}