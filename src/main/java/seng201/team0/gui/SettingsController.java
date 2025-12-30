package seng201.team0.gui;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.layout.Pane;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;

import seng201.team0.GameEnvironment;
import seng201.team0.services.MusicManager;
import seng201.team0.services.SceneSwitcher;

/**
 * Controller class for managing the settings view in the GUI.
 */
public class SettingsController {

    @FXML
    private TextField nameInput;
    @FXML
    private Slider roundsSlider;
    @FXML
    private Pane namePane;
    @FXML
    private Pane roundsPane;
    @FXML
    private Label greetingLabel;
    @FXML
    private Label errorLabel;
    @FXML
    private Button pauseButton;

    private Stage primaryStage;
    public GameEnvironment gameEnvironment;

    /**
     * Initializes the controller class. This method is automatically called
     * after the fxml file has been loaded.
     */
    @FXML
    public void initialize() {
        // Add key event handler for nameInput
        nameInput.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                onConfirmClicked1();
            }
        });
    }

    /**
     * Handles the action when the confirm button is clicked for the name input.
     * Validates the name and updates the game environment accordingly.
     */
    @FXML
    public void onConfirmClicked1(){
        String name = nameInput.getText();
        String regex = "^[a-zA-Z0-9]*$";
        if (name.length() < 3 || name.length() > 15) {
            errorLabel.setText("Name must be between 3 and 15 characters.");
        } else if (!name.matches(regex)){
            errorLabel.setText("Name must not contain special characters.");
        } else {
            errorLabel.setText("");
            GameEnvironment.getInstance().setName(nameInput.getText());
            show(roundsPane);
            disable(namePane);
            greetingLabel.setText("Hi, "+GameEnvironment.getInstance().getName());
        }
    }

    /**
     * Handles the action when the confirm button is clicked for the rounds input.
     * Updates the number of rounds in the game environment and switches the scene.
     */
    @FXML
    public void onConfirmClicked2(){
        int numRounds = (int) roundsSlider.getValue();
        GameEnvironment gameEnvironment = GameEnvironment.getInstance();
        gameEnvironment.setNumRounds(numRounds);
        SceneSwitcher.switchToMap(primaryStage, gameEnvironment);
    }

    /**
     * Toggles the music pause and unpause state.
     * Updates the text of the pause button accordingly.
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
     * Sets up the initial view state.
     *
     * @param primaryStage The primary stage of the application.
     */
    public void init(Stage primaryStage){
        this.primaryStage = primaryStage;
        show(namePane);
        disable(roundsPane);
        if (MusicManager.isPaused()) {
            pauseButton.setText("Unpause Music");
        } else {
            pauseButton.setText("Pause Music");
        }
    }

    /**
     * Shows the specified pane by making it visible and enabled.
     *
     * @param pane The pane to be shown.
     */
    public void show(Pane pane){
        pane.setVisible(true);
        pane.setDisable(false);
    }

    /**
     * Hides the specified pane by making it invisible and disabled.
     *
     * @param pane The pane to be hidden.
     */
    public void disable(Pane pane){
        pane.setVisible(false);
        pane.setDisable(true);
    }
}

