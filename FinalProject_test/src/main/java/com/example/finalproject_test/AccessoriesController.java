package com.example.finalproject_test;

import javafx.fxml.FXML;
import javafx.scene.input.MouseButton;
import javafx.scene.control.Label;
import org.controlsfx.control.ToggleSwitch;

import java.util.List;
import java.util.Map;


public class AccessoriesController extends BaseController{
    @FXML private Label usernameLabel;
    @FXML private Label statusLabel;
    @FXML private Label goBackHome;
    @FXML private ToggleSwitch hornSwitch;
    @FXML private ToggleSwitch chokerSwitch;
    @FXML private ToggleSwitch ribbonSwitch;
    @FXML private ToggleSwitch headbandSwitch;
    @FXML private ToggleSwitch nekomimiSwitch;

    @Override
    protected void onVTSClientSet() {
        if (statusLabel != null && this.vtsClient != null) {
            statusLabel.setText("Connection Status : Connected");
            usernameLabel.setText("Username : oyanmaa");
        }
    }

    @FXML
    private void initialize() {
        initHome();
        initAccessoriesSwitches();
    }

    private void initHome(){
        if (goBackHome == null) return;
        goBackHome.setOnMouseClicked(event -> {
            if (event.getButton() != MouseButton.PRIMARY) return;
            clickSound();
            clickMotion(goBackHome);
            SceneManager.switchScene(goBackHome, SceneManager.AppScene.HOME, getVtsClient());
        });
    }
    private void initAccessoriesSwitches() {
        List<ToggleSwitch> switches = List.of(hornSwitch, chokerSwitch, ribbonSwitch, headbandSwitch, nekomimiSwitch);
        Map<ToggleSwitch, String> files = Map.of(
                hornSwitch, "Standard.exp3.json",
                chokerSwitch, "Shock.exp3.json",
                ribbonSwitch, "Cry.exp3.json",
                headbandSwitch, "Heart.exp3.json",
                nekomimiSwitch, "Heart.exp3.json"
        );
        files.forEach((toggleSwitch, fileName) -> {
            toggleSwitch.selectedProperty().addListener((obs, oldVal, isSelected) -> {
                if (isSelected) {
                    System.out.println("オン: " + fileName + " を適用");
                } else {
                    System.out.println("オフ: " + fileName + " を解除");
                }
            });
        });
    }
}
