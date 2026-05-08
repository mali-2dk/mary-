package xust.demo.course.dao;

import java.sql.*;
import java.util.ArrayList;
import xust.demo.ConnectionUtil;
import xust.demo.Result;
import xust.demo.course.domain.Course;

public class CourseDaoImpl implements CourseDao {

    // 初始化课程表（如果不存在则创建）
    @Override
    public Result init() {
        Result res = new Result(false);
        String createTableSql = "CREATE TABLE IF NOT EXISTS Course (" +
                "cno TEXT PRIMARY KEY," +
                "cname TEXT NOT NULL," +
                "credit REAL," +
                "hours INTEGER" +
                ")";
        try (Connection conn = ConnectionUtil.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(createTableSql);
            res.code = 0;
            res.message = "课程表初始化成功";
        } catch (Exception e) {
            e.printStackTrace();
            res.message = e.getMessage();
        }
        return res;
    }

    // 将 Course 对象填充到 PreparedStatement（用于插入）
    private void fillStatement(Course course, PreparedStatement pstmt) throws SQLException {
        pstmt.setString(1, course.getCno());
        pstmt.setString(2, course.getCname());
        pstmt.setDouble(3, course.getCredit() == null ? 0.0 : course.getCredit());
        pstmt.setInt(4, course.getHours() == null ? 0 : course.getHours());
    }

    // 从 ResultSet 提取 Course 对象
    private Course toCourse(ResultSet rs) throws SQLException {
        Course course = new Course();
        course.setCno(rs.getString("cno"));
        course.setCname(rs.getString("cname"));
        course.setCredit(rs.getDouble("credit"));
        course.setHours(rs.getInt("hours"));
        return course;
    }

    // 插入课程
    @Override
    public Result create(Course course) {
        Result res = new Result(false);
        if (course == null) {
            res.message = "课程对象为空";
            return res;
        }
        String sql = "INSERT INTO Course(cno, cname, credit, hours) VALUES(?,?,?,?)";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            fillStatement(course, pstmt);
            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                res.code = 0;
                res.data = affected;
            } else {
                res.message = "插入失败，可能课程号已存在";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            res.message = e.getMessage();
        }
        return res;
    }

    // 删除课程（扩展）
    @Override
    public Result delete(String cno) {
        Result res = new Result(false);
        String sql = "DELETE FROM Course WHERE cno = ?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cno);
            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                res.code = 0;
                res.data = affected;
            } else {
                res.message = "未找到课程号 " + cno;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            res.message = e.getMessage();
        }
        return res;
    }

    // 修改课程（扩展）
    @Override
    public Result update(Course course) {
        Result res = new Result(false);
        if (course == null || course.getCno() == null) return res;
        String sql = "UPDATE Course SET cname=?, credit=?, hours=? WHERE cno=?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, course.getCname());
            pstmt.setDouble(2, course.getCredit() == null ? 0.0 : course.getCredit());
            pstmt.setInt(3, course.getHours() == null ? 0 : course.getHours());
            pstmt.setString(4, course.getCno());
            int affected = pstmt.executeUpdate();
            if (affected > 0) {
                res.code = 0;
                res.data = affected;
            } else {
                res.message = "更新失败，课程号不存在";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            res.message = e.getMessage();
        }
        return res;
    }

    // 查询单个课程（扩展）
    @Override
    public Result get(String cno) {
        Result res = new Result(false);
        String sql = "SELECT * FROM Course WHERE cno = ?";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, cno);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Course course = toCourse(rs);
                res.code = 0;
                res.data = course;
            } else {
                res.message = "未找到课程号 " + cno;
            }
            ConnectionUtil.closeRs(rs);
        } catch (SQLException e) {
            e.printStackTrace();
            res.message = e.getMessage();
        }
        return res;
    }

    // 查询所有课程（扩展）
    @Override
    public Result getAll() {
        Result res = new Result(false);
        String sql = "SELECT * FROM Course";
        try (Connection conn = ConnectionUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            ArrayList<Course> list = new ArrayList<>();
            while (rs.next()) {
                list.add(toCourse(rs));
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