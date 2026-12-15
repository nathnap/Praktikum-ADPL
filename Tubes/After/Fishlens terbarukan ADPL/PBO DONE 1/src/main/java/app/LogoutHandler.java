package app;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

/** Menangani proses logout yang digunakan oleh seluruh halaman GUI. */
public final class LogoutHandler {

    private LogoutHandler() {
    }

    public static void logout(JFrame currentWindow, ApplicationFactory applicationFactory) {
        int pilihan = JOptionPane.showConfirmDialog(
                currentWindow,
                "Apakah kamu yakin mau keluar?",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (pilihan == JOptionPane.YES_OPTION) {
            applicationFactory.clearUserSession();

            GUI.Login login = applicationFactory.createLogin();
            login.setVisible(true);

            currentWindow.dispose();
        }
    }
}
