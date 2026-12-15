package gui;

import javafx.scene.Scene;
import java.net.URL;

public class ThemeManager {

    private static boolean darkMode = false;

    private static final String LIGHT_THEME = "/css/light.css";
    private static final String DARK_THEME = "/css/dark.css";

    // Apply the current theme
    public static void applyTheme(Scene scene) {

        String themePath;

        if (darkMode) {
            themePath = DARK_THEME;
        } else {
            themePath = LIGHT_THEME;
        }

        URL stylesheet = ThemeManager.class.getResource(themePath);

        if (stylesheet == null) {
            System.err.println("Theme file not found: " + themePath);
            return;
        }

        scene.getStylesheets().clear();
        scene.getStylesheets().add(stylesheet.toExternalForm());
    }

    // Switch between light and dark mode
    public static void toggleTheme(Scene scene) {

        darkMode = !darkMode;
        applyTheme(scene);
    }

    // Enable light mode
    public static void setLightMode(Scene scene) {

        darkMode = false;
        applyTheme(scene);
    }

    // Enable dark mode
    public static void setDarkMode(Scene scene) {

        darkMode = true;
        applyTheme(scene);
    }

    // Check the current theme
    public static boolean isDarkMode() {

        return darkMode;
    }

    // Return the current theme name
    public static String getThemeName() {

        if (darkMode) {
            return "Dark Mode";
        }

        return "Light Mode";
    }
}