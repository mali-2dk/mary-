package xust.demo.stu.dao;

import xust.demo.Result;
import xust.demo.stu.domain.Student;

public interface StudentDao {
    // 初始化表
    Result init();
    // 增
    Result create(Student stu);
    // 删（可根据学号）
    Result delete(String no);
    // 改
    Result update(Student stu);
    // 查单个
    Result get(String no);
    // 查所有
    Result getAll();
}