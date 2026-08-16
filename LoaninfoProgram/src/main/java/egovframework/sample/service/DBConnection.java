package egovframework.sample.service;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection connect() {
        Connection conn = null;

        try {
            // DB 접속 정보는 소스코드에 하드코딩하지 않고 환경변수에서 읽는다.
            // 실행 전 예시:
            //   export DB_URL=jdbc:oracle:thin:@localhost:1522:orcl
            //   export DB_USER=lib02
            //   export DB_PASSWORD=****
            String url = System.getenv("DB_URL");
            String user = System.getenv("DB_USER");
            String password = System.getenv("DB_PASSWORD");

            Class.forName("oracle.jdbc.driver.OracleDriver");
            conn = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            System.out.println(e);
        }

        return conn;
    }
}
