package gui;

import java.util.ArrayList;
import java.util.function.Consumer;

import javafx.animation.Transition;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class Navigation extends VBox {

    private final ArrayList<Button> navigationButtons;

    private final ArrayList<String> buttonNames;
    private final ArrayList<String> buttonIcons;

    private final Consumer<String> pageHandler;

    private boolean collapsed = false;

    private Label brandTitle;
    private Label brandSubtitle;
    private Label workspaceLabel;
    private Label insightsLabel;
    private Label footerLabel;
    private Label versionLabel;

    private Button themeButton;
    private Button collapseButton;

    private Transition sidebarAnimation;

    private static final double EXPANDED_WIDTH = 245;
    private static final double COLLAPSED_WIDTH = 88;


    // Constructor

    public Navigation(Consumer<String> pageHandler) {

        this.pageHandler = pageHandler;

        navigationButtons = new ArrayList<>();
        buttonNames = new ArrayList<>();
        buttonIcons = new ArrayList<>();

        getStyleClass().add("sidebar");

        setPrefWidth(EXPANDED_WIDTH);
        setMinWidth(EXPANDED_WIDTH);
        setMaxWidth(EXPANDED_WIDTH);

        createSidebar();

        setActivePage("Dashboard");
    }


    // Create the complete sidebar

    private void createSidebar() {

        // Branding

        brandTitle = new Label("VITALIS");
        brandTitle.getStyleClass().add("brand-title");

        brandSubtitle = new Label("Hospital Management");
        brandSubtitle.getStyleClass().add("brand-subtitle");

        collapseButton = new Button("\u2261");
        collapseButton.getStyleClass().add("theme-button");

        collapseButton.setTooltip(
            new Tooltip("Collapse or expand sidebar")
        );

        collapseButton.setOnAction(event -> toggleSidebar());

        Region brandSpacer = new Region();

        HBox.setHgrow(brandSpacer, Priority.ALWAYS);

        HBox brandHeader = new HBox(
            8,
            brandTitle,
            brandSpacer,
            collapseButton
        );

        brandHeader.setAlignment(Pos.CENTER_LEFT);

        VBox brandBox = new VBox(
            4,
            brandHeader,
            brandSubtitle
        );


        // Workspace section

        workspaceLabel = new Label("WORKSPACE");

        workspaceLabel.getStyleClass().add("sidebar-section");

        Button dashboardButton = createNavButton(
            "\u25A6", "Dashboard"
        );

        Button patientsButton = createNavButton(
            "\u2659", "Patients"
        );

        Button doctorsButton = createNavButton(
            "\u271A", "Doctors"
        );

        Button wardsButton = createNavButton(
            "\u25A4", "Wards"
        );


        // Insights section

        insightsLabel = new Label("INSIGHTS");

        insightsLabel.getStyleClass().add("sidebar-section");

        Button searchButton = createNavButton(
            "\u2315", "Search Records"
        );

        Button reportsButton = createNavButton(
            "\u25A5", "Reports"
        );


        // Flexible empty space

        Region spacer = new Region();

        VBox.setVgrow(spacer, Priority.ALWAYS);


        // Theme switch button

        themeButton = new Button();

        themeButton.getStyleClass().add("theme-button");

        themeButton.setMaxWidth(Double.MAX_VALUE);

        themeButton.setTooltip(
            new Tooltip("Switch application theme")
        );

        updateThemeButton();

        themeButton.setOnAction(event -> {

            if (getScene() != null) {

                ThemeManager.toggleTheme(getScene());

                updateThemeButton();
            }
        });


        // Footer

        versionLabel = new Label("VITALIS v1.0");

        versionLabel.getStyleClass().add("footer-text");

        footerLabel = new Label(
            "Smarter Management.\nBetter Care."
        );

        footerLabel.getStyleClass().add("footer-text");

        VBox footer = new VBox(
            6,
            versionLabel,
            footerLabel
        );


        // Add all components

        getChildren().addAll(

            brandBox,

            workspaceLabel,

            dashboardButton,
            patientsButton,
            doctorsButton,
            wardsButton,

            insightsLabel,

            searchButton,
            reportsButton,

            spacer,

            new Separator(),

            themeButton,

            footer
        );
    }


    // Create a reusable navigation button

    private Button createNavButton(
        String icon,
        String pageName
    ) {

        Button button = new Button(
            icon + "   " + pageName
        );

        button.getStyleClass().add("nav-button");

        button.setMaxWidth(Double.MAX_VALUE);

        button.setTooltip(new Tooltip(pageName));

        button.setOnAction(event -> {

            setActivePage(pageName);

            pageHandler.accept(pageName);
        });

        navigationButtons.add(button);

        buttonNames.add(pageName);

        buttonIcons.add(icon);

        return button;
    }


    // Highlight the currently selected page

    public void setActivePage(String pageName) {

        for (int i = 0; i < navigationButtons.size(); i++) {

            Button button = navigationButtons.get(i);

            button.getStyleClass().remove("active");

            if (buttonNames.get(i).equals(pageName)) {

                button.getStyleClass().add("active");
            }
        }
    }


    // Collapse or expand the sidebar

    private void toggleSidebar() {

        collapsed = !collapsed;

        if (sidebarAnimation != null) {

            sidebarAnimation.stop();
        }

        double startWidth = getWidth();

        if (startWidth <= 0) {

            startWidth = getPrefWidth();
        }

        double targetWidth;

        if (collapsed) {

            targetWidth = COLLAPSED_WIDTH;

        } else {

            targetWidth = EXPANDED_WIDTH;
        }

        final double initialWidth = startWidth;

        // Update labels and navigation buttons

        updateSidebarContent();

        // Smooth width animation

        sidebarAnimation = new Transition() {

            {
                setCycleDuration(Duration.millis(220));
            }

            @Override
            protected void interpolate(double fraction) {

                double width = initialWidth
                    + (targetWidth - initialWidth) * fraction;

                setPrefWidth(width);
                setMinWidth(width);
                setMaxWidth(width);
            }
        };

        sidebarAnimation.play();
    }


    // Update sidebar content after collapsing

    private void updateSidebarContent() {

        brandTitle.setVisible(!collapsed);
        brandTitle.setManaged(!collapsed);

        brandSubtitle.setVisible(!collapsed);
        brandSubtitle.setManaged(!collapsed);

        workspaceLabel.setVisible(!collapsed);
        workspaceLabel.setManaged(!collapsed);

        insightsLabel.setVisible(!collapsed);
        insightsLabel.setManaged(!collapsed);

        footerLabel.setVisible(!collapsed);
        footerLabel.setManaged(!collapsed);

        versionLabel.setVisible(!collapsed);
        versionLabel.setManaged(!collapsed);


        for (int i = 0; i < navigationButtons.size(); i++) {

            Button button = navigationButtons.get(i);

            if (collapsed) {

                button.setText(buttonIcons.get(i));

                button.setAlignment(Pos.CENTER);

            } else {

                button.setText(
                    buttonIcons.get(i)
                    + "   "
                    + buttonNames.get(i)
                );

                button.setAlignment(Pos.CENTER_LEFT);
            }
        }

        updateThemeButton();
    }


    // Update the theme button text

    private void updateThemeButton() {

        if (ThemeManager.isDarkMode()) {

            if (collapsed) {

                themeButton.setText("\u2600");

            } else {

                themeButton.setText("\u2600   Light Mode");
            }

        } else {

            if (collapsed) {

                themeButton.setText("\u263E");

            } else {

                themeButton.setText("\u263E   Dark Mode");
            }
        }
    }


    // Check sidebar state

    public boolean isCollapsed() {

        return collapsed;
    }
}