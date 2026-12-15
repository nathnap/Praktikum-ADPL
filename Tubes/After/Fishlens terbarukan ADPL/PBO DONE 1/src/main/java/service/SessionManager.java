package service;

/** Operasi untuk mengubah atau menghapus session pengguna. */
public interface SessionManager extends UserContext {
    void setCurrentUserId(int id);
    void clearCurrentUser();
}
