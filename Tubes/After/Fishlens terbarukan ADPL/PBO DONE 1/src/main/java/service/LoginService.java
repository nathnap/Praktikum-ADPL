package service;

import database.DatabaseAccess;
import java.sql.ResultSet;

/** Memeriksa email dan password tanpa mengubah session pengguna. */
public class LoginService implements AuthenticationService {
    private final DatabaseAccess db;

    public LoginService(DatabaseAccess db) {
        this.db = db;
    }

    @Override
    public LoginResult prosesLogin(String email, String password) {
        String query = "SELECT id, role FROM tabel_user WHERE email = '" + email
                + "' AND password = '" + password + "'";
        ResultSet rs = null;

        try {
            db.openConnection();
            rs = db.getData(query);

            if (rs != null && rs.next()) {
                return new LoginResult(rs.getInt("id"), rs.getString("role"));
            }
        } catch (java.sql.SQLException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            db.closeConnection();
        }
        return null;
    }
}
