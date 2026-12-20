package realproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    // 1. DB 기본 커넥션 정보 작성
    private static final String URL = "jdbc:mariadb://localhost:3306/real_project?sslMode=disable";
    private static final String USER = "root";
    private static final String PW = "YOUR_PASSWORD";

    // 2. throws SQLException: 연결하다가 문제가 생길시(DB off or pw X일 때 그 처리를 이 메서드를 호출한 쪽에 넘김)
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USER, PW);
    }
}