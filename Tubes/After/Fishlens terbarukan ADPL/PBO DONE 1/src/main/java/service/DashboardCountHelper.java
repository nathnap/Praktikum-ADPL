package service;

import database.DatabaseAccess;
import java.sql.ResultSet;

/**
 * Mengambil jumlah data untuk kartu ringkasan dashboard.
 * Kelas ini hanya menangani proses teknis penghitungan data.
 */
public class DashboardCountHelper {

    private final DatabaseAccess db;

    public DashboardCountHelper(DatabaseAccess db) {
        this.db = db;
    }

    public String getCount(String query, String errorMessage) {
        String total = "0";

        try {
            db.openConnection();
            ResultSet result = db.getData(query);

            if (result != null && result.next()) {
                total = result.getString("total");
            }
        } catch (Exception e) {
            System.out.println(errorMessage + ": " + e.getMessage());
        } finally {
            db.closeConnection();
        }

        return total;
    }
}
