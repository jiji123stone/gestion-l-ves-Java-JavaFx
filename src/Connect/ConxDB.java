package Connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConxDB {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/ecole?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "";

    // Connexion partagée
    private static Connection connexion = null;

    // Obtenir la connexion
    public static Connection getInstance() {
        try {
            // Si la connexion est null ou fermée, on la recrée
            if (connexion == null || connexion.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connexion = DriverManager.getConnection(DB_URL, USER, PASS);
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return connexion;
    }
}
