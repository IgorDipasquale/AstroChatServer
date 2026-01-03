package serverHTTPS.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtil {
	private static final String URL = "jdbc:mariadb://10.194.181.31:6767/AstroChat";
    private static final String USER = "astrochat_user";
    private static final String PASSWORD = "mia_password"; 

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
