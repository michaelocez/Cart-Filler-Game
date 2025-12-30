package seng201.team0.services;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import seng201.team0.GameEnvironment;
import seng201.team0.gui.MainController;
import seng201.team0.gui.MapController;
import seng201.team0.gui.SettingsController;

import java.io.IOException;

/**
 * SceneSwitcher is a utility class responsible for switching between different scenes in the application.
 * It provides methods to switch to the Settings, Main, and Map scenes.
 */
public class SceneSwitcher {

    /**
     * Switches the scene to the Settings scene.
     *
     * @param primaryStage The primary stage where the scene will be set.
     */
    public static void switchToSettings(Stage primaryStage) {
        try {
            // Load the Settings FXML file
            FXMLLoader settingsLoader = new FXMLLoader(SceneSwitcher.class.getResource("/fxml/Settings.fxml"));
            Parent settingsRoot = settingsLoader.load();

            // Get the controller for the Settings scene and initialize it
            SettingsController settingsController = settingsLoader.getController();
            settingsController.init(primaryStage);

            // Create a new scene with the loaded root and set it on the primary stage
            Scene settingsScene  = new Scene(settingsRoot, 800, 600);
            primaryStage.setScene(settingsScene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Switches the scene to the Main scene.
     *
     * @param primaryStage The primary stage where the scene will be set.
     */
    public static void switchToMain(Stage primaryStage) {
        try {
            // Load the Main FXML file
            FXMLLoader mainLoader = new FXMLLoader(SceneSwitcher.class.getResource("/fxml/Main.fxml"));
            Parent mainRoot = mainLoader.load();

            // Get the controller for the Main scene and initialize it
            MainController MainController = mainLoader.getController();
            MainController.init(primaryStage);

            // Create a new scene with the loaded root and set it on the primary stage
            Scene mainScene = new Scene(mainRoot, 800, 600);
            primaryStage.setScene(mainScene);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Switches the scene to the Map scene.
     *
     * @param primaryStage The primary stage where the scene will be set.
     * @param gameEnvironment The game environment instance to be passed to the MapController.
     */
    public static void switchToMap(Stage primaryStage, GameEnvironment gameEnvironment) {
        try {
            // Load the Map FXML file
            FXMLLoader mapLoader = new FXMLLoader(SceneSwitcher.class.getResource("/fxml/Map.fxml"));
            Parent mapRoot = mapLoader.load();

            // Get the controller for the Map scene and initialize it with the game environment
            MapController mapController = mapLoader.getController();
            mapController.init(primaryStage, gameEnvironment);

            // Create a new scene with the loaded root and set it on the primary stage
            Scene mapScene = new Scene(mapRoot, 800, 600);
            primaryStage.setScene(mapScene);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
