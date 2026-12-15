package service;

/** Menyimpan session pengguna yang sedang login. */
public final class UserSession implements SessionManager {
    private static final UserSession INSTANCE = new UserSession();
    private static int userId;

    private UserSession() {
    }

    public static UserSession getInstance() {
        return INSTANCE;
    }

    public static int getUserId() {
        return userId;
    }

    public static void setUserId(int id) {
        userId = id;
    }

    @Override
    public int currentUserId() {
        return userId;
    }

    @Override
    public void setCurrentUserId(int id) {
        userId = id;
    }

    @Override
    public void clearCurrentUser() {
        userId = 0;
    }
}
