package xust.demo.stu.dao;

import java.sql.*;
import java.util.ArrayList;
import xust.demo.ConnectionUtil;
import xust.demo.Result;
import xust.demo.stu.domain.Student;

public class StudentDaoImpl implements StudentDao {

    // 初始化数据表
    @Override
    public Result init() {
        Result res = new Result(false);
        String createTableSql = "CREATE TABLE IF NOT EXISTS Student (" +
                "no TEXT PRIMARY KEY," +
                "name TEXT NOT NULL," +
                "gender TEXT," +
                "age INTEGER," +
                "dept TEXT" +
                ")";
        try (Connection conn = ConnectionUtil.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(createTableSql);
            res.code = 0;
            res.message = "表初始化成功";
        } catch (Exception e) {
            e.printStackTrace();
            res.message = e.getMessage();
        }
        return res;
    }

    // 将 Student 对象填充到 PreparedStatement
    private void fillStatement(Student stu, PreparedStatement pstmt) throws SQLException {
        pstmt.setString(1, stu.getNo());
        pstmt.setString(2, stu.getName());
        pstmt.setString(3, stu.getGender());
        pstmt.setInt(4, stu.getAge());
        pstmt.setString(5, stu.getDept());
    }

    // 从 ResultSet 提取 Student 对象
    private Student toStudent(ResultSet rs) throws SQLException {
        Student stu = new Student();
        stu.setNo(rs.getString("no"));
        stu.setName(rs.getString("name"));
        stu.setGender(rs.getString("gender"));
        stu.setAge(rs.getInt("age"));
        stu.setDept(rs.getString("dept"));
        return stu;
    }

    @Override
    public Result create(Student stu) {
        Result res = new Result(false);
        if (stu == null) {
            res.message = "学生对象为空";
            return res;
        }
        String sql = "INSERT INTO Student(no, name, gender, age, dept) VALUES(?,?,?,?,?)";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            fillStatement(stu, pstmt);
            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                res.code = 0;
                res.data = affected;
            } else {
                res.message = "插入失败，可能学号已存在";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            res.message = e.getMessage();
        }
        return res;
    }

    @Override
    public Result delete(String no) {
        Result res = new Result(false);
        String sql = "DELETE FROM Student WHERE no = ?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, no);
            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                res.code = 0;
                res.data = affected;
            } else {
                res.message = "未找到学号为 " + no + " 的学生";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            res.message = e.getMessage();
        }
        return res;
    }

    @Override
    public Result update(Student stu) {
        Result res = new Result(false);
        if (stu == null || stu.getNo() == null) return res;
        String sql = "UPDATE Student SET name=?, gender=?, age=?, dept=? WHERE no=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, stu.getName());
            pstmt.setString(2, stu.getGender());
            pstmt.setInt(3, stu.getAge());
            pstmt.setString(4, stu.getDept());
            pstmt.setString(5, stu.getNo());
            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                res.code = 0;
                res.data = affected;
            } else {
                res.message = "更新失败，学号不存在";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            res.message = e.getMessage();
        }
        return res;
    }

    @Override
    public Result get(String no) {
        Result res = new Result(false);
        String sql = "SELECT * FROM Student WHERE no = ?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, no);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Student stu = toStudent(rs);
                res.code = 0;
                res.data = stu;
            } else {
                res.message = "未找到学号为 " + no + " 的学生";
            }
            ConnectionUtil.closeRs(rs);
        } catch (SQLException e) {
            e.printStackTrace();
            res.message = e.getMessage();
        }
        return res;
    }

    @Override
    public Result getAll() {
        Result res = new Result(false);
        String sql = "SELECT * FROM Student";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            ArrayList<Student> list = new ArrayList<>();
            while (rs.next()) {
                list.add(toStudent(rs));
            }
            res.code = 0;
            res.data = list;
        } catch (SQLException e) {
            e.printStackTrace();
            res.message = e.getMessage();
        }
        return res;
    }
}