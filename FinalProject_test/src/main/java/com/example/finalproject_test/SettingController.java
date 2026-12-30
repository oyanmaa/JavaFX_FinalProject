package com.example.finalproject_test;

import javafx.fxml.FXML;
import javafx.scene.input.MouseButton;
import javafx.scene.control.Label;


public class SettingController extends BaseController{
    @FXML private Label usernameLabel;
    @FXML private Label statusLabel;
    @FXML private Label goBackHome;

    @Override
    protected void onVTSClientSet() {
        System.out.println("HomeController: VTSClient を受け取りました！");
        if (statusLabel != null && this.vtsClient != null) {
            statusLabel.setText("Connection Status : Connected");
            usernameLabel.setText("Username : oyanmaa");
        }
    }

    @FXML
    private void initialize() {
        initHome();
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
}
