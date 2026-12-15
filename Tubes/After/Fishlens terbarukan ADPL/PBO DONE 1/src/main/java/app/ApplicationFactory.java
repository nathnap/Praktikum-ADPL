package app;

import database.DatabaseConnection;
import service.AdminDashboardService;
import service.ArtikelService;
import service.AuthenticationService;
import service.EnsiklopediaService;
import service.FavoritService;
import service.ForumService;
import service.LoginService;
import service.PenggunaService;
import service.ProfilService;
import service.SessionManager;
import service.UserDashboardService;
import service.UserSession;

/**
 * Tempat perakitan dependency aplikasi FishLens.
 * Kelas GUI menerima service dari sini, bukan membuat service sendiri.
 */
public class ApplicationFactory {
    private final SessionManager sessionManager;
    private final AuthenticationService authenticationService;
    private final ArtikelService artikelService;
    private final AdminDashboardService adminDashboardService;
    private final UserDashboardService userDashboardService;
    private final EnsiklopediaService ensiklopediaService;
    private final FavoritService favoritService;
    private final ForumService forumService;
    private final PenggunaService penggunaService;
    private final ProfilService profilService;

    public ApplicationFactory() {
        this.sessionManager = UserSession.getInstance();

        // Setiap service menerima dependency melalui constructor.
        authenticationService = new LoginService(new DatabaseConnection());
        artikelService = new ArtikelService(new DatabaseConnection());
        adminDashboardService = new AdminDashboardService(new DatabaseConnection());
        userDashboardService = new UserDashboardService(new DatabaseConnection(), sessionManager);
        ensiklopediaService = new EnsiklopediaService(new DatabaseConnection());
        favoritService = new FavoritService(new DatabaseConnection(), sessionManager);
        forumService = new ForumService(new DatabaseConnection(), sessionManager);
        penggunaService = new PenggunaService(new DatabaseConnection());
        profilService = new ProfilService(new DatabaseConnection(), sessionManager);
    }

    public void setCurrentUserId(int userId) {
        sessionManager.setCurrentUserId(userId);
    }

    public void clearUserSession() {
        sessionManager.clearCurrentUser();
    }

    public AuthenticationService getAuthenticationService() {
        return authenticationService;
    }

    public ArtikelService getArtikelService() {
        return artikelService;
    }

    public AdminDashboardService getAdminDashboardService() {
        return adminDashboardService;
    }

    public UserDashboardService getUserDashboardService() {
        return userDashboardService;
    }

    public EnsiklopediaService getEnsiklopediaService() {
        return ensiklopediaService;
    }

    public FavoritService getFavoritService() {
        return favoritService;
    }

    public ForumService getForumService() {
        return forumService;
    }

    public PenggunaService getPenggunaService() {
        return penggunaService;
    }

    public ProfilService getProfilService() {
        return profilService;
    }

    public GUI.Login createLogin() {
        return new GUI.Login(authenticationService, this);
    }

    public GUI.Artikel createArtikel() {
        return new GUI.Artikel(artikelService, favoritService, this);
    }

    public GUI.ArtikelAdmin createArtikelAdmin() {
        return new GUI.ArtikelAdmin(artikelService, favoritService, this);
    }

    public GUI.Dasdboard createUserDashboard() {
        return new GUI.Dasdboard(ensiklopediaService, forumService, userDashboardService, this);
    }

    public GUI.DashboardAdmin createAdminDashboard() {
        return new GUI.DashboardAdmin(adminDashboardService, this);
    }

    public GUI.DashboardMentor createMentorDashboard() {
        return new GUI.DashboardMentor(this);
    }

    public GUI.EnsiklopediaAdmin createEnsiklopediaAdmin() {
        return new GUI.EnsiklopediaAdmin(ensiklopediaService, this);
    }

    public GUI.Ensiklopedia_Ikan createEnsiklopedia() {
        return new GUI.Ensiklopedia_Ikan(ensiklopediaService, favoritService, this);
    }

    public GUI.Forum createForum() {
        return new GUI.Forum(forumService, favoritService, this);
    }

    public GUI.ForumAdmin createForumAdmin() {
        return new GUI.ForumAdmin(forumService, this);
    }

    public GUI.PenggunaAdmin createPenggunaAdmin() {
        return new GUI.PenggunaAdmin(penggunaService, this);
    }

    public GUI.Profil createProfil() {
        return new GUI.Profil(profilService, this);
    }
}
