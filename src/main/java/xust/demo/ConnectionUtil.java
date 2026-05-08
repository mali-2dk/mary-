package xust.demo;

import java.sql.*;

public class ConnectionUtil {

    // 获取数据库连接（自动创建 d:/stu.db）
    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection("jdbc:sqlite:d:/stu.db");
        } catch (Exception e) {
            System.err.println(e.getClass().getName() + ": " + e.getMessage());
            System.exit(0);
        }
        return conn;
    }

    // 关闭连接
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try { conn.close(); } catch (Exception e) { e.printStackTrace(); }
        }
    }

    // 关闭 Statement
    public static void closeStmt(Statement stmt) {
        if (stmt != null) {
            try { stmt.close(); } catch (Exception e) { e.printStackTrace(); }
        }
    }

    // 关闭 PreparedStatement
    public static void closePstmt(PreparedStatement pstmt) {
        if (pstmt != null) {
            try { pstmt.close(); } catch (Exception e) { e.printStackTrace(); }
        }
    }

    // 关闭 ResultSet
    public static void closeRs(ResultSet rs) {
        if (rs != null) {
            try { rs.close(); } catch (Exception e) { e.printStackTrace(); }
        }
    }
}