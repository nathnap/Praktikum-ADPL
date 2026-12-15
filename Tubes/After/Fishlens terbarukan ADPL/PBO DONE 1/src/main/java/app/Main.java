package app;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/** Titik awal aplikasi FishLens. */
public class Main {
    public static void main(String[] args) {
            ApplicationFactory application = new ApplicationFactory();
            application.createLogin().setVisible(true);
    }
}
