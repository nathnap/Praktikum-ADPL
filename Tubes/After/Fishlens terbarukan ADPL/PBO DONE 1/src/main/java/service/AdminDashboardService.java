package service;

import database.DatabaseAccess;

/** Menangani ringkasan dashboard untuk Admin. */
public class AdminDashboardService {
    private final DatabaseAccess db;
    private final DashboardCountHelper countHelper;

    public AdminDashboardService(DatabaseAccess db) {
        this.db = db;
        this.countHelper = new DashboardCountHelper(db);
    }

    // 1. Menghitung Total Pengguna
    public String getTotalPengguna() {
        return countHelper.getCount(
            "SELECT COUNT(*) AS total FROM tabel_user",
            "Error total pengguna"
        );
    }

    public String getArtikelPending() {
        return countHelper.getCount(
            "SELECT COUNT(*) AS total FROM tabel_artikel WHERE status = 'Pending'",
            "Error artikel pending"
        );
    }

    public String getTotalIkanSemua() {
        return countHelper.getCount(
            "SELECT COUNT(*) AS total FROM tabel_ikan",
            "Error total ikan"
        );
    }

    public java.sql.ResultSet getPendaftarTerbaru() {
        db.openConnection();
        return db.getData(
            "SELECT nama, email, role, tingkat_keanggotaan, tanggal_daftar "
            + "FROM tabel_user ORDER BY id DESC LIMIT 5"
        );
    }
}
