package com.example.finalproject_test;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseButton;
import org.controlsfx.control.ToggleSwitch;

import java.util.List;
import java.util.Map;

public class EmotionsController extends BaseController {

    @FXML private Label usernameLabel;
    @FXML private Label statusLabel;
    @FXML private Label goBackHome;

    @FXML private ToggleSwitch standardSwitch;
    @FXML private ToggleSwitch shockSwitch;
    @FXML private ToggleSwitch crySwitch;
    @FXML private ToggleSwitch heartSwitch;

    private boolean syncingSwitch = false;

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
        initExclusiveSwitches();
    }

    private void initHome() {
        if (goBackHome == null) return;
        goBackHome.setOnMouseClicked(event -> {
            if (event.getButton() != MouseButton.PRIMARY) return;
            clickSound();
            clickMotion(goBackHome);
            SceneManager.switchScene(goBackHome, SceneManager.AppScene.HOME, getVtsClient());
        });
    }

    private void initExclusiveSwitches() {
        List<ToggleSwitch> switches = List.of(standardSwitch, shockSwitch, crySwitch, heartSwitch);
        Map<ToggleSwitch, String> files = Map.of(
                standardSwitch, "Standard.exp3.json",
                shockSwitch,    "Shock.exp3.json",
                crySwitch,      "Cry.exp3.json",
                heartSwitch,    "Heart.exp3.json"
        );

        for (ToggleSwitch sw : switches) {
            if (sw == null) continue;
            sw.selectedProperty().addListener((obs, oldVal, newVal) -> {
                if (syncingSwitch) return;
                syncingSwitch = true;
                try {
                    if (newVal) {
                        for (ToggleSwitch other : switches) {
                            if (other != null && other != sw && other.isSelected()) {
                                other.setSelected(false);
                                sendSwitch(files.get(other), false);
                            }
                        }
                        sendSwitch(files.get(sw), true);
                    } else if (switches.stream().noneMatch(s -> s != null && s.isSelected())) {
                        // 全OFF禁止：全部外れたら Standard に戻す
                        standardSwitch.setSelected(true);
                        sendSwitch(files.get(standardSwitch), true);
                    } else {
                        sendSwitch(files.get(sw), false);
                    }
                } finally {
                    syncingSwitch = false;
                }
            });
        }

        if (standardSwitch != null) {
            syncingSwitch = true;
            standardSwitch.setSelected(true);
            syncingSwitch = false;
            sendSwitch(files.get(standardSwitch), true);
        }
    }

    private void sendSwitch(String file, boolean active) {
        if (file != null && vtsClient != null && vtsClient.isOpen()) {
            vtsClient.setExpressionActive(file, active);
        }
    }
}