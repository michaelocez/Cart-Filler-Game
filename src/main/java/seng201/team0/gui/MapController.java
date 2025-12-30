package seng201.team0.gui;

import javafx.animation.AnimationTimer;
import javafx.animation.Interpolator;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;
import seng201.team0.GameEnvironment;
import seng201.team0.models.Cart;
import seng201.team0.models.Health;
import seng201.team0.models.Tower;
import seng201.team0.services.SceneSwitcher;
import seng201.team0.services.MusicManager;

import java.util.*;

/**
 * Controller class for managing the map view in the GUI.
 */
public class MapController {
    private Stage primaryStage;
    private int currentWave = 1;
    private GameEnvironment gameEnvironment;
    private int selectedTowerIndex = -1;
    private int selectedUpgradeTowerIndex = -1;
    private int enemyHealthIncrease;
    private final Tower[] selectedTowers = new Tower[5];
    private final Tower[] itemSlots = new Tower[8];
    private final Tower[] placedTowersList = new Tower[4];
    private Tower towerToPlace;
    private Tower towerToUpgrade;
    private final List<ImageView> enemies = new ArrayList<>();
    private Pane root;
    private boolean spawning = false;
    private boolean sellMode = false;
    private boolean uniqueResource = false;
    private String difficulty; //use this to determine difficulty
    private Button highlightedBuyButton;
    private Button highlightedItemButton;
    private final List<Button> placedTowers = new ArrayList<>();
    private final Map<Button, Tower> buttonTowerMap = new HashMap<>();
    private final Map<ImageView, TranslateTransition> activeTransitions = new HashMap<>();
    private String randomEvent;


    @FXML
    private Pane pickTowersPane;
    @FXML
    private Pane selectDifficultyPane;
    @FXML
    private Pane losePane;
    @FXML
    private Pane winPane;
    @FXML
    private Pane hotbarPane;
    @FXML
    private Pane shopInventoryPane;
    @FXML
    private Pane postWaveUpgradePane;
    @FXML
    private Label waveCounter;
    @FXML
    private Label nameLabel;
    @FXML
    private Label costLabel;
    @FXML
    private Label shopNameLabel;
    @FXML
    private Label shopCostLabel;
    @FXML
    private Label cashLabel;
    @FXML
    private Label resourceAmountLabel;
    @FXML
    private Label secondsPerAttackLabel;
    @FXML
    private Label shopRALabel;
    @FXML
    private Label shopSPRLabel;
    @FXML
    private Button towerButton1;
    @FXML
    private Button towerButton2;
    @FXML
    private Button towerButton3;
    @FXML
    private Button towerButton4;
    @FXML
    private Button selectedTower1;
    @FXML
    private Button selectedTower2;
    @FXML
    private Button selectedTower3;
    @FXML
    private Button buyTower1;
    @FXML
    private Button buyTower2;
    @FXML
    private Button buyTower3;
    @FXML
    private Button buyTower4;
    @FXML
    private Button buyTower5;
    @FXML
    private Button bagPlaced1;
    @FXML
    private Button bagPlaced2;
    @FXML
    private Button bagPlaced3;
    @FXML
    private Button bagPlaced4;
    @FXML
    private Button bagReserve1;
    @FXML
    private Button bagReserve2;
    @FXML
    private Button bagReserve3;
    @FXML
    private Button bagReserve4;
    @FXML
    private Button bagReserve5;
    @FXML
    private Button shopTower1;
    @FXML
    private Button shopTower2;
    @FXML
    private Button shopTower3;
    @FXML
    private Button shopTower4;
    @FXML
    private Button placeTower1;
    @FXML
    private Button placeTower2;
    @FXML
    private Button placeTower3;
    @FXML
    private Button placeTower4;
    @FXML
    private Button shopUpgrade1;
    @FXML
    private Button shopUpgrade2;
    @FXML
    private Button shopUpgrade3;
    @FXML
    private Button shopUpgrade4;
    @FXML
    private Button bagItem1;
    @FXML
    private Button bagItem2;
    @FXML
    private Button bagItem3;
    @FXML
    private Button bagItem4;
    @FXML
    private Button bagItem5;
    @FXML
    private Button bagItem6;
    @FXML
    private Button bagItem7;
    @FXML
    private Button bagItem8;
    @FXML
    private Button startWaveButton;
    @FXML
    private Button shopButton;
    @FXML
    private Button sellButton;
    @FXML
    private Button pauseButton;
    @FXML
    private Label winLabel;
    @FXML
    private Label lostLabel;
    @FXML
    private Label scoreLabel;
    @FXML
    private Label winScore;
    @FXML
    private Label lostScore;
    @FXML
    private Label alertLabel;
    @FXML
    private Pane alertPane;

    /**
     * Handles the event when the Confirm button is clicked.
     */
    @FXML
    private void onConfirmClicked() {
        gameEnvironment.setTowerList(Arrays.stream(selectedTowers).filter(Objects::nonNull).toList());
        disable(pickTowersPane);
        show(selectDifficultyPane);

        setupTowerButton(buyTower1, 0);
        setupTowerButton(buyTower2, 1);
        setupTowerButton(buyTower3, 2);
    }

    /**
     * Handles the event when the Easy difficulty button is clicked.
     */
    @FXML
    private void onEasyClicked() {
        // These can set enemy hp or speed or whatever
        difficulty = "Easy";
        disable(selectDifficultyPane);
        enemyHealthIncrease++;
        show(alertPane);
        alertLabel.setText(randomEvent);
    }

    /**
     * Handles the event when the Hard difficulty button is clicked.
     */
    @FXML
    private void onHardClicked() {
        difficulty = "Hard";
        // These can set enemy hp or speed or whatever
        disable(selectDifficultyPane);
        enemyHealthIncrease += 2;
        show(alertPane);
        alertLabel.setText(randomEvent);
    }

    /**
     * Handles the event when the Start Wave button is clicked.
     */
    @FXML
    private void onStartWaveClicked() {
        startWaveSpawning();
        startWaveButton.setDisable(true);
        startWaveButton.setOpacity(0);
        shopButton.setDisable(true);
        shopButton.setOpacity(0);
        disable(hotbarPane);
        disable(alertPane);
        alertLabel.setText("");


        //making sure cant sell during wave
        sellMode = true;
        onSellClicked();
    }

    /**
     * Handles the event when the Play Again button is clicked.
     */
    @FXML
    private void onPlayAgain() {
        gameEnvironment.resetScore();
        gameEnvironment.resetCash();
        SceneSwitcher.switchToMain(primaryStage);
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
     * Handles the action when the Towers do more damage button is clicked.
     * Increases the resource amount per load for each tower in the game.
     * Disables the post-wave upgrade pane and shows the select difficulty pane.
     */
    @FXML
    private void onDamageAmpClicked() {
        disable(postWaveUpgradePane);
        for (Button towerButton : placedTowers) {
            Tower tower = buttonTowerMap.get(towerButton);
            tower.increaseResourceAmount();
        }
        show(selectDifficultyPane);
    }

    /**
     * Handles the action when the Towers Load button is clicked.
     * Decreases the seconds between each attack for each tower in the game.
     * Disables the post-wave upgrade pane and shows the select difficulty pane.
     */
    @FXML
    private void onAttackSpeedAmpClicked() {
        disable(postWaveUpgradePane);
        for (Button towerButton : placedTowers) {
            Tower tower = buttonTowerMap.get(towerButton);
            tower.decreaseSecondsPerAttack();
        }
        show(selectDifficultyPane);
    }

    /**
     * Handles the action when the Gain more Cash button is clicked.
     * Increases the cash amount by 150 in the game.
     * Disables the post-wave upgrade pane and shows the select difficulty pane.
     */
    @FXML
    private void onCashGrabClicked() {
        disable(postWaveUpgradePane);
        updateCash(150);
        updateCashLabel();
        show(selectDifficultyPane);
    }

    /**
     * Handles the action when the Shop/Inventory button is clicked.
     * Shows the shop inventory pane, clones the hotbar to the reserve, and clones the placed towers to the bag.
     * Disables and hides the shop button.
     */
    @FXML
    private void onShopClicked() {
        show(shopInventoryPane);
        cloneHotbarToReserve();
        clonePlacedTowersToBag();
        shopButton.setDisable(true);
        shopButton.setVisible(false);

    }

    /**
     * Handles the action when the Buy button is clicked.
     * Depending on whether a tower or an upgrade is selected, it purchases the tower or upgrade,
     * deducts the cost from the player's cash.
     */
    @FXML
    private void onBuyClicked() {
        int towerInt = 0;

        if (selectedTowerIndex != -1) {
            List<Button> buyTowerButtons = List.of(buyTower1, buyTower2, buyTower3, buyTower4, buyTower5);

            if (gameEnvironment.getCash() >= Integer.parseInt(gameEnvironment.getDefaultTowers().get(selectedTowerIndex).getCost())) {
                for (int i = 0; i < selectedTowers.length; i++) {
                    if (selectedTowers[i] == null) {
                        selectedTowers[i] = gameEnvironment.getDefaultTowers().get(selectedTowerIndex);
                        towerInt = i;
                        break;
                    }
                }

                for (Button button : buyTowerButtons) {
                    if (button.getGraphic() == null) {
                        setupTowerButton(button, towerInt);
                        break;
                    }
                }
                gameEnvironment.updateCash(-Integer.parseInt(gameEnvironment.getDefaultTowers().get(selectedTowerIndex).getCost()));
                cashLabel.setText("CASH: " + gameEnvironment.getCash());
                cloneHotbarToReserve();
            } else {
                System.out.println("NO MONEY!");
            }
        } else if (selectedUpgradeTowerIndex != -1) {
            List<Button> itemButtons = List.of(bagItem1, bagItem2, bagItem3, bagItem4, bagItem5, bagItem6, bagItem7, bagItem8);


            if (gameEnvironment.getCash() >= Integer.parseInt(gameEnvironment.getUpgradeTowers().get(selectedUpgradeTowerIndex).getCost())) {
                for (int i = 0; i < itemSlots.length; i++) {
                    if (itemSlots[i] == null) {
                        itemSlots[i] = gameEnvironment.getUpgradeTowers().get(selectedUpgradeTowerIndex);
                        towerInt = i;
                        break;
                    }
                }

                for (Button button : itemButtons) {
                    if (button.getGraphic() == null) {
                        button.setGraphic(getImageSized(itemSlots[towerInt].getName(), 35));
                        break;
                    }
                }
                gameEnvironment.updateCash(-Integer.parseInt(gameEnvironment.getUpgradeTowers().get(selectedUpgradeTowerIndex).getCost()));
                cashLabel.setText("CASH: " + gameEnvironment.getCash());
                cloneHotbarToReserve();
            } else {
                System.out.println("NO MONEY!");
            }
        }

    }

    /**
     * Handles the mouse entering the Shop button area.
     * Changes the background color of the button to a semi-transparent black.
     */
    @FXML
    private void onMouseEnterShop() {
        shopButton.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);");
    }

    /**
     * Handles the mouse exiting the Shop button area.
     * Restores the background color of the button to transparent.
     */
    @FXML
    private void onMouseExitShop() {
        shopButton.setStyle("-fx-background-color: transparent;");
    }

    /**
     * Handles the action when the Close Shop button is clicked.
     * Disables the shop inventory pane and enables the shop button.
     */
    @FXML
    private void onCloseShopClicked() {
        disable(shopInventoryPane);
        shopButton.setDisable(false);
        shopButton.setVisible(true);
    }

    /**
     * Handles the action when the "Sell" button is clicked.
     * If sell mode is not active, activates sell mode:
     *   - Highlights placed towers with a gray background and a border.
     *   - Enables tower buttons for selling.
     *   - Sets up sell action for each tower button.
     * If sell mode is active, deactivates sell mode:
     *   - Removes highlighting and border from placed towers.
     *   - Disables tower buttons for selling.
     */
    @FXML
    private void onSellClicked() {
        if (!sellMode) {
            sellMode = true;
            sellButton.setStyle("-fx-background-color: #b3b3b3;");
            for (Button towerButton : placedTowers) {
                towerButton.setStyle("-fx-background-color: #dddddd; -fx-border-color: #b3b3b3;");
                towerButton.setDisable(false);

                towerButton.setPrefSize(75, 75);
                towerButton.setTranslateX(0);
                towerButton.setTranslateY(0);

                towerButton.setOnAction(event -> {
                    int cashGiven = Integer.parseInt(buttonTowerMap.get(towerButton).getCost());
                    int cashReceived = cashGiven / 2;
                    updateCash(cashReceived);
                    placedTowers.remove(towerButton);
                    buttonTowerMap.remove(towerButton);
                    towerButton.setGraphic(null);
                    towerButton.setText("Place Tower");
                    resetTowerButton(towerButton);
                    onSellClicked();
                });

            }

        } else {
            sellMode = false;
            sellButton.setStyle("-fx-background-color: #dddddd;");
            for (Button towerButton : placedTowers) {
                towerButton.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-padding: 0;");
                towerButton.setDisable(true);
                towerButton.setOpacity(1.0);

                towerButton.setPrefSize(300, 300);
                towerButton.setTranslateX(-125);
                towerButton.setTranslateY(-125);
            }
        }
    }

    /**
     * Initializes the MapController with the primary stage and game environment.
     *
     * @param primaryStage    the primary stage of the application.
     * @param gameEnvironment the game environment containing game state and data.
     */
    public void init(Stage primaryStage, GameEnvironment gameEnvironment) {
        this.primaryStage = primaryStage;
        this.gameEnvironment = gameEnvironment;
        this.root = (Pane) primaryStage.getScene().getRoot();
        List<Button> selectedTowerButtons = List.of(selectedTower1, selectedTower2, selectedTower3);
        List<Button> towerButtons = List.of(towerButton1, towerButton2, towerButton3, towerButton4);
        List<Button> itemButtons = List.of(bagItem1, bagItem2, bagItem3, bagItem4, bagItem5, bagItem6, bagItem7, bagItem8);
        List<Button> bagList = List.of(bagPlaced1, bagPlaced2, bagPlaced3, bagPlaced4);
        List<Button> reserveList = List.of(bagReserve1, bagReserve2, bagReserve3, bagReserve4, bagReserve5);
        updateWaveCounter();

        show(pickTowersPane);
        disable(selectDifficultyPane);
        disable(losePane);
        disable(winPane);
        disable(postWaveUpgradePane);
        disable(shopInventoryPane);
        disable(alertPane);

        if (MusicManager.isPaused()) {
            pauseButton.setText("Unpause Music");
        } else {
            pauseButton.setText("Pause Music");
        }

        for (int i = 0; i < towerButtons.size(); i++) {
            int finalI = i; // variables used within lambdas must be final
            towerButtons.get(i).setOnAction(event -> {
                updateStats(gameEnvironment.getDefaultTowers().get(finalI));
                selectedTowerIndex = finalI;
                selectedUpgradeTowerIndex = -1;
                towerButtons.forEach(button -> {
                    if (button == towerButtons.get(finalI)) {
                        button.setStyle("-fx-background-color: #b3b3b3; -fx-background-radius: 5;");
                    } else {
                        button.setStyle("");
                    }
                });
            });
        }

        for (int i = 0; i < selectedTowerButtons.size(); i++) {
            int finalI = i;
            selectedTowerButtons.get(i).setOnAction(event -> {
                if (selectedTowerIndex != -1) {
                    String towerName = gameEnvironment.getDefaultTowers().get(selectedTowerIndex).getName();
                    ImageView imageView = getImageSized(towerName, 80);
                    selectedTowerButtons.get(finalI).setGraphic(imageView);
                    selectedTowers[finalI] = gameEnvironment.getDefaultTowers().get(selectedTowerIndex);
                }
            });
        }

        for (int i = 0; i < selectedTowers.length; i++) {
            if (i <= 2) {
                setupTowerButton(selectedTowerButtons.get(i), i);
            }
        }

        setupBuyTowerButtons();
        setupPlaceTowerButtons();
        setupShopTowerButtons();

        List<Button> upgradeButtons = List.of(shopUpgrade1, shopUpgrade2, shopUpgrade3, shopUpgrade4);
        for (int i = 0; i < upgradeButtons.size(); i++) {
            int finalI = i; // variables used within lambdas must be final
            upgradeButtons.get(i).setOnAction(event -> {
                updateShopStats(gameEnvironment.getUpgradeTowers().get(finalI));
                selectedUpgradeTowerIndex = finalI;
                selectedTowerIndex = -1;
            });
        }

        for (int i = 0; i < itemButtons.size(); i++) {
            int finalI = i;
            itemButtons.get(i).setOnAction(event -> {
                if (itemSlots[finalI] != null) {
                    updateShopStats(itemSlots[finalI]);
                }
                if (itemSlots[finalI] != null) {
                    towerToUpgrade = itemSlots[finalI];
                    itemSlots[finalI] = null;
                    highlightedItemButton = (Button) event.getSource();
                }
            });
        }

        for (int i = 0; i < bagList.size(); i++) {
            int finalI = i;
            bagList.get(i).setOnAction(event -> {
                if (placedTowersList[finalI] != null) {
                    updateShopStats(placedTowersList[finalI]);
                }
                if (highlightedItemButton != null) {
                    handleUpgradeTower((Button) event.getSource());
                }
            });
        }

        setupOnActionEvents(reserveList, selectedTowers);

    }

    /**
     * Shows the specified pane by making it visible and enabled.
     *
     * @param pane The pane to be shown.
     */
    public void show(Pane pane) {
        pane.setVisible(true);
        pane.setDisable(false);
    }

    /**
     * Hides the specified pane by making it invisible and disabled.
     *
     * @param pane The pane to be hidden.
     */
    public void disable(Pane pane) {
        pane.setVisible(false);
        pane.setDisable(true);
    }

    /**
     * Increases the score in the game environment by the specified number of points.
     * Updates the score label.
     *
     * @param points The number of points to increase the score by.
     */
    public void increaseScore(int points) {
        gameEnvironment.increaseScore(points);
        updateScoreLabel();
    }

    /**
     * Updates the score label to display the current score from the game environment.
     */
    private void updateScoreLabel() {
        scoreLabel.setText("Score: " + gameEnvironment.getScore());
    }

    /**
     * Updates the cash amount in the game environment by the given value.
     * Updates the cash label.
     *
     * @param value The value by which to update the cash amount.
     */
    public void updateCash(int value) {
        gameEnvironment.updateCash(value);
        updateCashLabel();
    }

    /**
     * Updates the cash label to display the current cash amount from the game environment.
     */
    private void updateCashLabel() {
        cashLabel.setText("Cash: " + gameEnvironment.getCash());
    }

    /**
     * Gets the image path based on the tower name.
     *
     * @param towerName the name of the tower.
     * @return the image path corresponding to the tower name.
     */
    private String getImagePathByTowerName(String towerName) {
        return switch (towerName) {
            case "Mort Goldman" -> "/images/Gold.png";
            case "Lumberjack" -> "/images/Wood.png";
            case "Santa" -> "/images/Coal.png";
            case "Wizard" -> "/images/Wizard.png";
            case "Wizard Upgrade" -> "/images/WizardUp.png";
            case "Santa Upgrade" -> "/images/CoalUp.png";
            case "Mort Goldman Upgrade" -> "/images/GoldUp.png";
            case "Lumberjack Upgrade" -> "/images/WoodUp.png";
            default -> "/images/default.png"; // Fallback image
        };
    }

    /**
     * Gets the cart type image path based on the cart name.
     *
     * @param cartName the name of the cart.
     * @return the image path corresponding to the cart name.
     */
    private String getCartTypeByName(String cartName){
        return switch (cartName){
            case "All" -> "/images/Cart.png";
            case "Fire" -> "/images/CartFire.png";
            case "Coal" -> "/images/CartCoal.png";
            case "Gold" -> "/images/CartGold.png";
            case "Wood" -> "/images/CartWood.png";
            default -> "/images/default.png";
        };
    }

    /**
     * Gets the original tower name from its upgrade name.
     *
     * @param upgradeName the name of the upgrade.
     * @return the original tower name corresponding to the upgrade name.
     */
    private String getTowerNameFromUpgrade(String upgradeName) {
        return switch (upgradeName) {
            case "Wizard Upgrade" -> "Wizard";
            case "Santa Upgrade" -> "Santa";
            case "Mort Upgrade" -> "Mort Goldman";
            case "Lumberjack Upgrade" -> "Lumberjack";
            default -> "";
        };
    }

    /**
     * Gets an image with a tower name.
     *
     * @param name The name of the tower.
     * @param size The size of the image to retrieve.
     * @return An ImageView object representing the tower image.
     */
    private ImageView getImageSized(String name, int size) {
        String imagePath = getImagePathByTowerName(name);
        Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream(imagePath)));
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(size);
        imageView.setFitHeight(size);
        return imageView;
    }

    /**
     * Sets up on-action events for a list of buttons and towers.
     *
     * @param buttonList the list of buttons to set up actions for.
     * @param towerList  the list of towers corresponding to the buttons.
     */
    private void setupOnActionEvents(List<Button> buttonList, Tower[] towerList) {
        for (int i = 0; i < buttonList.size(); i++) {
            int finalI = i;
            buttonList.get(i).setOnAction(event -> {
                if (towerList[finalI] != null) {
                    updateShopStats(towerList[finalI]);
                }
            });
        }
    }

    /**
     * Sets up the buy tower buttons.
     */
    private void setupBuyTowerButtons() {
        List<Button> buyTowerButtons = List.of(buyTower1, buyTower2, buyTower3, buyTower4, buyTower5);
        for (int i = 0; i < buyTowerButtons.size(); i++) {
            int finalI = i;
            buyTowerButtons.get(i).setOnAction(event -> {
                if (selectedTowers[finalI] != null) {
                    towerToPlace = selectedTowers[finalI];
                    selectedTowers[finalI] = null;
                    highlightedBuyButton = (Button) event.getSource();
                }
            });
        }
    }

    /**
     * Sets up the place tower buttons.
     */
    private void setupPlaceTowerButtons() {
        List<Button> placeTowerButtons = List.of(placeTower1, placeTower2, placeTower3, placeTower4);
        for (Button placeTowerButton : placeTowerButtons) {
            placeTowerButton.setOnAction(event -> {
                handlePlaceTower((Button) event.getSource());
                highlightedBuyButton.setGraphic(null);
            });
        }

    }

    /**
     * Handles the event when a tower is placed.
     *
     * @param placeTowerButton the button representing the placement of the tower.
     */
    private void handlePlaceTower(Button placeTowerButton) {
        if (towerToPlace != null) {

            // Customize tower appearance
            placeTowerButton.setText(null);
            placeTowerButton.setGraphic(getImageSized(towerToPlace.getName(), 75));
            placeTowerButton.setStyle("-fx-background-color: transparent; -fx-border-color: transparent; -fx-padding: 0;");
            placeTowerButton.setDisable(true);
            placeTowerButton.setOpacity(1.0);

            placeTowerButton.setPrefSize(300, 300);
            placeTowerButton.setTranslateX(-125);
            placeTowerButton.setTranslateY(-125);

            associateTowerWithButton(towerToPlace, placeTowerButton);
            placedTowers.add(placeTowerButton);

            towerToPlace = null; // Reset after placing
        }
    }

    /**
     * Handles the event when a tower is upgraded.
     *
     * @param upgradeTowerButton the button representing the upgrade of the tower.
     */
    private void handleUpgradeTower(Button upgradeTowerButton) {
        List<Button> bagList = List.of(bagPlaced1, bagPlaced2, bagPlaced3, bagPlaced4);
        List<Button> placeTowerButtons = List.of(placeTower1, placeTower2, placeTower3, placeTower4);
        int index = bagList.indexOf(upgradeTowerButton);

        if (towerToUpgrade != null) {
            if (Objects.equals(getTowerNameFromUpgrade(towerToUpgrade.getName()), placedTowersList[index].getName())) {
                upgradeTowerButton.setGraphic(getImageSized(towerToUpgrade.getName(), 35));
                placedTowersList[index].applyUpgrades();
                placeTowerButtons.get(index).setGraphic(getImageSized(towerToUpgrade.getName(), 75));
                towerToUpgrade = null;
                highlightedItemButton.setGraphic(null);
            } else {
                System.out.println("Upgrade not same as tower");
            }
        }
    }

    /**
     * Sets up the shop tower buttons.
     */
    private void setupShopTowerButtons() {
        List<Button> shopTowerButtons = List.of(shopTower1, shopTower2, shopTower3, shopTower4);
        for (int i = 0; i < shopTowerButtons.size(); i++) {
            int finalI = i;
            shopTowerButtons.get(i).setOnAction(event -> {
                updateShopStats(gameEnvironment.getDefaultTowers().get(finalI));
                selectedTowerIndex = finalI;
            });
        }
    }

    /**
     * Starts the spawning process for enemy carts.
     * Increases the number of enemies and decreases the spawn rate over waves.
     */
    private void startWaveSpawning() {
        int enemyIncreaseByWave = 3 + (currentWave - 1) / 2;
        int increaseSpawnRate = 2000000000 - currentWave * 100000000;
        // Start the spawning process if it's not already running
        if (!spawning) {
            spawning = true;
            // Start a timer or animation timeline to control the waves
            AnimationTimer timer = new AnimationTimer() {
                private long lastSpawnTime = 0;
                private int enemiesSpawned = 0;

                @Override
                public void handle(long now) {
                    if (now - lastSpawnTime >= increaseSpawnRate) {
                        spawnEnemy(difficulty);
                        enemiesSpawned++;
                        lastSpawnTime = now;
                        if (enemiesSpawned >= enemyIncreaseByWave) {
                            stop();
                            enemiesSpawned = 0;
                            spawning = false;
                        }
                    }
                }
            };
            timer.start();
        }
    }

    /**
     * Spawns an enemy cart.
     *
     * @param difficulty the difficulty level determining cart properties.
     */
    private void spawnEnemy(String difficulty) {
        Cart cart = new Cart(difficulty);
        Health hp = new Health(cart.getResourceNeeded());
        int duration = cart.getSecondsOnScreen();
        cart.increaseMaxHealth(enemyHealthIncrease);

        root = (Pane) primaryStage.getScene().getRoot();
        Image image;
        if (uniqueResource){
            image = new Image(getCartTypeByName(cart.getResourceType()));
        }
        else{
            image = new Image("/images/Cart.png");
        }

        ImageView enemy = new ImageView();
        enemy.setFitHeight(75);
        enemy.setFitWidth(75);
        enemy.setImage(image);

        root.getChildren().add(enemy);
        enemies.add(enemy);

        // Set initial position of the enemy
        enemy.setTranslateX(0);
        enemy.setTranslateY(260);

        // Move the enemy across the screen
        startEnemyTransition(enemy, duration);
        if (!uniqueResource){
            checkCollisions(enemy, hp);
        }
        else{
            checkCollisionsUnique(enemy, hp, cart);
        }
    }

    /**
     * Creates a TranslateTransition for moving an enemy across the screen.
     *
     * @param enemy the enemy cart ImageView.
     * @param duration the duration of the transition.
     * @return the TranslateTransition object.
     */
    private TranslateTransition enemyTransition(ImageView enemy, int duration) {
        TranslateTransition transition = new TranslateTransition(Duration.seconds(duration), enemy);
        transition.setToX(800);

        transition.setInterpolator(Interpolator.LINEAR);
        transition.setOnFinished(event -> {
            // Remove the enemy from the root pane
            root.getChildren().remove(enemy);
            lostLabel.setText(gameEnvironment.getName() + "\nHAS LOST!!!");
            lostScore.setText("Score: " + gameEnvironment.getScore());
            show(losePane);
            losePane.toFront();
        });

        return transition;
    }

    /**
     * Starts the enemy transition animation.
     *
     * @param enemy the enemy cart ImageView.
     * @param duration the duration of the transition.
     */
    private void startEnemyTransition(ImageView enemy, int duration) {
        TranslateTransition transition = enemyTransition(enemy, duration);
        activeTransitions.put(enemy, transition);
        transition.play();
    }

    /**
     * Associates a tower with a button.
     *
     * @param tower the tower object.
     * @param button the button representing the tower.
     */
    public void associateTowerWithButton(Tower tower, Button button) {
        buttonTowerMap.put(button, tower);
    }

    /**
     * Checks for collisions between enemy carts and towers.
     *
     * @param enemy the enemy cart ImageView.
     * @param hp the health object representing the cart's health.
     */
    private void checkCollisions(ImageView enemy, Health hp) {
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                for (Button towerButton : placedTowers) {
                    Tower tower = buttonTowerMap.get(towerButton);
                    if (tower.canAttack() && enemy.getBoundsInParent().intersects(towerButton.getBoundsInParent())) {
                        // Collision detected, apply damage to the cart
                        int damage = tower.getDamage();
                        hp.takeDamage(damage);
                        tower.attack(); // Start cooldown
                        System.out.println("Enemy HP after attack: " + hp.getCurrentHealth());
                        // if cart is destroyed
                        if (hp.getCurrentHealth() <= 0) {
                            // destroy cart
                            TranslateTransition transition = activeTransitions.remove(enemy);
                            if (Objects.equals(difficulty, "Easy")) {
                                increaseScore(5);
                                updateCash(50);
                            } else {
                                increaseScore(10);
                                updateCash(20);
                            }
                            if (transition != null) {
                                transition.stop();
                            }
                            root.getChildren().remove(enemy);
                            enemies.remove(enemy);
                            stop();
                        }
                    }
                }
                //round finish
                if (!spawning && enemies.isEmpty()) {
                    nextWave();
                }
            }
        };
        timer.start();
    }

    /**
     * Checks for collisions between a unique enemy cart and towers.
     *
     * @param enemy the enemy cart ImageView.
     * @param hp the health object representing the cart's health.
     * @param cart the unique cart object.
     */
    private void checkCollisionsUnique(ImageView enemy, Health hp, Cart cart){
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                for (Button towerButton : placedTowers) {
                    Tower tower = buttonTowerMap.get(towerButton);
                    if (cart.canBeAttacked(tower.getName())){
                        if (tower.canAttack() && enemy.getBoundsInParent().intersects(towerButton.getBoundsInParent())) {
                            // Collision detected, apply damage to the cart
                            int damage = tower.getDamage();
                            hp.takeDamage(damage);
                            tower.attack(); // Start cooldown
                            System.out.println("Enemy HP after attack: " + hp.getCurrentHealth());
                            // if cart is destroyed
                            if (hp.getCurrentHealth() <= 0) {
                                // destroy cart
                                TranslateTransition transition = activeTransitions.remove(enemy);
                                if (Objects.equals(difficulty, "Easy")) {
                                    increaseScore(5);
                                    updateCash(50);
                                } else {
                                    increaseScore(10);
                                    updateCash(20);
                                }
                                if (transition != null) {
                                    transition.stop();
                                }
                                root.getChildren().remove(enemy);
                                enemies.remove(enemy);
                                stop();
                            }
                        }
                    }
                }
                //round finish
                if (!spawning && enemies.isEmpty()) {
                    nextWave();
                }
            }
        };
        timer.start();
    }

    /**
     * Makes the game go to the next wave, updating wave information and enabling controls.
     * Displays a victory screen if all waves have been completed.
     */
    public void nextWave() {
        if (currentWave < gameEnvironment.getNumRounds()) {
            currentWave++;
            if (currentWave == 5){
                uniqueResource = true;
            }
            randomEvent = gameEnvironment.handleRandomEvents(placedTowers, buttonTowerMap);
            updateWaveCounter();
            Node[] controls = {buyTower1, buyTower2, buyTower3, buyTower4, buyTower5, startWaveButton};
            for (Node control : controls) {
                control.setDisable(false);
            }
            startWaveButton.setOpacity(1);
            show(postWaveUpgradePane);
            shopButton.setDisable(false);
            shopButton.setOpacity(1);
            show(hotbarPane);
        } else {
            winLabel.setText(gameEnvironment.getName() + "\nHAS WON!!!");
            winScore.setText("Score: " + gameEnvironment.getScore());
            show(winPane);
        }
    }

    /**
     * Updates the wave counter label with the current wave information.
     */
    private void updateWaveCounter() {
        waveCounter.setText("Wave " + currentWave + "/" + gameEnvironment.getNumRounds());
    }

    /**
     * Updates the stats displayed for a given tower in the game.
     * Updates the name, cost, resource amount, and seconds per attack labels.
     *
     * @param tower The tower for which to update the stats.
     */
    private void updateStats(Tower tower) {
        nameLabel.setText("NAME: " + tower.getName());
        costLabel.setText("COST: " + tower.getCost());
        resourceAmountLabel.setText("RESOURCE AMOUNT: " + tower.getResourceAmount());
        secondsPerAttackLabel.setText("SECONDS PER ATTACK: " + tower.getSecondsPerAttack());
    }

    /**
     * Updates the stats displayed for a tower in the shop inventory.
     * Updates the name, cost, resource amount, and seconds per resource labels.
     *
     * @param tower The tower for which to update the shop stats.
     */
    private void updateShopStats(Tower tower) {
        shopNameLabel.setText("NAME: " + tower.getName());
        shopCostLabel.setText("COST: " + tower.getCost());
        shopRALabel.setText("RESOURCE AMOUNT: " + tower.getResourceAmount());
        shopSPRLabel.setText("SECONDS PER RESOURCE: " + tower.getSecondsPerAttack());
    }

    /**
     * Get the tower associated with a given button index.
     *
     * @param index The index of the tower button.
     * @return The tower associated with the button index, or null if not found.
     */
    private Tower getTowerFromButton(int index) {
        if (index >= 0 && index < selectedTowers.length) {
            return selectedTowers[index];
        } else {
            return null;
        }
    }

    /**
     * Sets up the tower button with a tower image.
     *
     * @param button The button to set up.
     * @param index The index of the tower.
     */
    private void setupTowerButton(Button button, int index) {
        Tower tower = getTowerFromButton(index);
        if (tower != null) {
            button.setGraphic(getImageSized(tower.getName(), 50));
        }
    }

    /**
     * Resets the action of a tower button to place a tower on click.
     * When the tower button is clicked, it calls the {@code handlePlaceTower} method
     * with the clicked button as the source of the event, and removes any image
     * from the highlighted buy button.
     *
     * @param towerButton The tower button to reset.
     */
    public void resetTowerButton(Button towerButton) {
        towerButton.setOnAction(event -> {
            handlePlaceTower((Button) event.getSource());
            highlightedBuyButton.setGraphic(null);
        });
    }

    /**
     * Clones the contents of the hotbar to the reserve area.
     * Copies the graphics of selected towers from the hotbar buttons
     * to the corresponding reserve buttons.
     */
    public void cloneHotbarToReserve() {
        List<Button> reserveList = List.of(bagReserve1, bagReserve2, bagReserve3, bagReserve4, bagReserve5);
        List<Button> buyTowerButtons = List.of(buyTower1, buyTower2, buyTower3, buyTower4, buyTower5);

        for (Button reserveButton : reserveList) {
            int index = reserveList.indexOf(reserveButton);

            if (buyTowerButtons.get(index).getGraphic() != null) {
                reserveButton.setGraphic(getImageSized(selectedTowers[index].getName(), 35));
            } else {
                reserveButton.setGraphic(null);
            }
        }
    }

    /**
     * Clones the placed towers to the bag area.
     * Copies the images of placed towers from the map to the bag buttons,
     * and updates the corresponding list of placed towers.
     */
    public void clonePlacedTowersToBag() {
        List<Button> bagList = List.of(bagPlaced1, bagPlaced2, bagPlaced3, bagPlaced4);
        List<Button> placedTowerList = List.of(placeTower1, placeTower2, placeTower3, placeTower4);

        for (Button bagButton : bagList) {
            int index = bagList.indexOf(bagButton);

            if (placedTowerList.get(index).getGraphic() != null) {
                placedTowersList[index] = buttonTowerMap.get(placedTowerList.get(index));
                bagButton.setGraphic(getImageSized(buttonTowerMap.get(placedTowerList.get(index)).getName(), 35));
            } else {
                placedTowersList[index] = null;
                bagButton.setGraphic(null);
            }
        }
    }
}