package service;

/** Data hasil autentikasi yang dikembalikan oleh LoginService. */
public class LoginResult {
    private final int userId;
    private final String role;

    public LoginResult(int userId, String role) {
        this.userId = userId;
        this.role = role;
    }

    public int getUserId() {
        return userId;
    }

    public String getRole() {
        return role;
    }
}
