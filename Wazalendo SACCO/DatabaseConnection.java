import java.io.File;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String DRIVER_CLASS = "net.ucanaccess.jdbc.UcanaccessDriver";
    private static final String DB_FILE = "C:/WazalendoDB/Wazalendo.accdb";
    private static final String DB_URL = "jdbc:ucanaccess://" + DB_FILE;

    public static Connection getConnection() throws SQLException {
        if (!new File(DB_FILE).exists()) {
            throw new SQLException("Database file was not found at " + DB_FILE);
        }

        try {
            Class.forName(DRIVER_CLASS);
        } catch (ClassNotFoundException e) {
            throw new SQLException("UCanAccess JDBC driver is not on the classpath.", e);
        }

        return DriverManager.getConnection(DB_URL);
    }

    public static void createMembersTableIfMissing(Connection conn) throws SQLException {
        if (tableExists(conn, "Members")) {
            return;
        }

        String sql = "CREATE TABLE Members (" +
                "MemberID TEXT(20) NOT NULL PRIMARY KEY, " +
                "FullName TEXT(100) NOT NULL, " +
                "NIN TEXT(14) NOT NULL, " +
                "PhoneNumber TEXT(10) NOT NULL, " +
                "InitialDeposit DOUBLE NOT NULL" +
                ")";

        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }

    private static boolean tableExists(Connection conn, String tableName) throws SQLException {
        DatabaseMetaData metaData = conn.getMetaData();

        try (ResultSet tables = metaData.getTables(null, null, tableName, null)) {
            if (tables.next()) {
                return true;
            }
        }

        try (ResultSet tables = metaData.getTables(null, null, tableName.toUpperCase(), null)) {
            return tables.next();
        }
    }
}
