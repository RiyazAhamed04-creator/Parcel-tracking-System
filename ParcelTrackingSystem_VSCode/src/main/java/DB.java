import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/parcel_tracking";
    private static final String USER = "root";

    // Change this to the same password you use in MySQL Workbench.
    private static final String PASSWORD = "8074";
    

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Connector/J is missing. Open this project as a Maven project in VS Code and wait for dependencies to download.", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
