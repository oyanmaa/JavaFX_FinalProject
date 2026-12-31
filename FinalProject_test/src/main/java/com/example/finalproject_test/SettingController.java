package com.example.finalproject_test;

import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.input.MouseButton;
import javafx.scene.control.Label;


public class SettingController extends BaseController{
    @FXML private Label usernameLabel;
    @FXML private Label statusLabel;
    @FXML private Label goBackHome;
    @FXML private Label loadedLabel;
    @FXML private Label modelnameLabel;
    @FXML private Label modelidLabel;
    @FXML private Slider volumeSlider;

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
        initVolumeSlider();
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
    private void initVolumeSlider() {
        if (volumeSlider == null) return;
        volumeSlider.setMin(0.0);
        volumeSlider.setMax(1.0);
        volumeSlider.setValue(getBgmVolume());

        volumeSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            System.out.println("slider: " + newVal);
            BaseController.setBgmVolume(newVal.doubleValue());
        });
    }
}
