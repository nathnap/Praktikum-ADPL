package service;

import database.DatabaseAccess;

/** Menangani ringkasan dashboard untuk pengguna/Penghobi. */
public class UserDashboardService {
    private final UserContext userContext;
    private final DashboardCountHelper countHelper;

    public UserDashboardService(DatabaseAccess db, UserContext userContext) {
        this.userContext = userContext;
        this.countHelper = new DashboardCountHelper(db);
    }

    public String getTotalIkan() {
        int myId = userContext.currentUserId();
        String query = "SELECT COUNT(*) AS total FROM tabel_ikan_favorit WHERE user_id = " + myId;

        return countHelper.getCount(query, "Error hitung ikan");
    }

    public String getTotalArtikelFavorit() {
        int myId = userContext.currentUserId();
        String query = "SELECT COUNT(*) AS total FROM tabel_artikel_disimpan WHERE user_id = " + myId;

        return countHelper.getCount(query, "Error hitung artikel favorit");
    }

    public String getTotalPostinganFavorit() {
        int myId = userContext.currentUserId();
        String query = "SELECT COUNT(*) AS total FROM tabel_postingan_disimpan WHERE user_id = " + myId;

        return countHelper.getCount(query, "Error hitung postingan favorit");
    }
}
