
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Informations basées sur ton test de connexion réussi dans DBeaver
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Brenston*";

    public static Connection getConnection() throws SQLException {
        try {
            // Chargement explicite du driver présent dans ton dossier lib
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("Erreur : Driver PostgreSQL non trouvé !");
            e.printStackTrace();
            throw new SQLException(e);
        }
    }


    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            if (conn != null) {
                System.out.println("✅ Connexion réussie à PostgreSQL !");
                conn.close();
            }
        } catch (SQLException e) {
            System.err.println("❌ Échec de la connexion.");
            e.printStackTrace();
        }
    }
}