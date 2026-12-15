package database;

import java.sql.ResultSet;

/**
 * Kontrak akses database yang digunakan oleh service.
 * Service bergantung pada kontrak ini, bukan pada implementasi JDBC langsung.
 */
public interface DatabaseAccess {
    void openConnection();
    ResultSet getData(String query);
    String executeStatement(String query);
    void closeConnection();
}
