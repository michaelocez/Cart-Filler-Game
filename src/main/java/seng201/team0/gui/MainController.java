package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import seng201.team0.services.SceneSwitcher;
import seng201.team0.services.MusicManager;

/**
 * Controller class for the main menu view of the application.
 */
public class MainController {
    private Stage primaryStage;

    @FXML
    private Button pauseButton;

    /**
     * Handles the event when the "Play" button is clicked.
     * Switches the scene to the settings view.
     */
    public void onPlayClicked() {
        SceneSwitcher.switchToSettings(primaryStage);
    }

    /**
     * Handles the event when the "Quit" button is clicked.
     * Exits the application with a status of 0.
     */
    @FXML
    public void onQuitClicked() {
        System.exit(0);
    }

    /**
     * Handles the event when the "Mute/Unmute" button is clicked.
     * Pauses or unpauses the music accordingly and updates the button text.
     */

    @FXML
    public void onPauseAndUnpause() {
        MusicManager.togglePause();
        if (MusicManager.isPaused()) {
            pauseButton.setText("Unpause Music");
        } else {
            pauseButton.setText("Pause Music");
        }
    }


    /**
     * Initializes the controller with the primary stage.
     * Sets the primary stage as non-resizable.
     *
     * @param primaryStage The primary stage of the JavaFX application.
     */
    public void init(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.primaryStage.setResizable(false);
        if (MusicManager.isPaused()) {
            pauseButton.setText("Unpause Music");
        } else {
            pauseButton.setText("Pause Music");
        }
    }
}