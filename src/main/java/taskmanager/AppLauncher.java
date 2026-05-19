package taskmanager;

/**
 * Launcher class — necessary workaround for the
 * "JavaFX runtime components are missing" error when running
 * directly from IntelliJ IDEA.
 *
 * Set THIS class (not Main) as the Run Configuration main class.
 */
public class AppLauncher {
    public static void main(String[] args) {
        Main.main(args);
    }
}
