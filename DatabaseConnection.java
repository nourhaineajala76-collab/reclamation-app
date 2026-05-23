import java.sql.*;

public class DatabaseConnection {

    private static final String DB_URL =
        "jdbc:mysql://127.0.0.1:3306/reclamations_db"
        + "?useSSL=false"
        + "&serverTimezone=UTC"
        + "&allowPublicKeyRetrieval=true"
        + "&useUnicode=true"
        + "&characterEncoding=UTF-8";

    private static final String DB_USER = "root";
    private static final String DB_PASS = "";   // laisser vide si XAMPP par défaut

    private static Connection conn;

    public static Connection get() throws SQLException {
        if (conn == null || conn.isClosed()) {
            try { Class.forName("com.mysql.cj.jdbc.Driver"); }
            catch (ClassNotFoundException e) {
                throw new SQLException(
                    "Driver MySQL manquant.\n" +
                    "Placez mysql-connector-j-X.X.X.jar dans le dossier src/\n" +
                    "et ajoutez-le au classpath lors de la compilation.", e);
            }
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        }
        return conn;
    }

    public static void close() {
        try { if (conn != null && !conn.isClosed()) conn.close(); }
        catch (SQLException ignored) {}
    }
}
