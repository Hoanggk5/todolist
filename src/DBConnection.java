import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConn() throws Exception {
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/test",
                "root",
                "123456");
    }
}
