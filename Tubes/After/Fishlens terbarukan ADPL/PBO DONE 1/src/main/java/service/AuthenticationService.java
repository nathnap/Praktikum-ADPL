package service;

/** Kontrak proses autentikasi yang digunakan oleh halaman Login. */
public interface AuthenticationService {
    LoginResult prosesLogin(String email, String password);
}
