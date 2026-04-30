import java.sql.Connection;
import java.sql.DriverManager;

public class VeritabaniBaglanti {
    public static Connection baglan() {
        try {
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/BankaDB", "root", "sifre");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}