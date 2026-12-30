package com.example.finalproject_test;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import java.util.Optional;

public class HomeController extends BaseController {
    @FXML private Label usernameLabel;
    @FXML private Label statusLabel;
    @FXML private Label emotionButton;
    @FXML private Label accessoriesButton;
    @FXML private Label logoutButton;
    @FXML private Label settingButton;

    @Override
    protected void onVTSClientSet() {
        if (statusLabel != null && this.vtsClient != null) {
            statusLabel.setText("Connection Status : Connected");
            usernameLabel.setText("Username : oyanmaa");
        }
    }

    @FXML
    private void initialize() {
        initAccessories();
        initEmotion();
        initLogout();
        initSetting();
    }

    private void initEmotion(){
        if (emotionButton == null) return;
        emotionButton.setOnMouseClicked(event -> {
            if (event.getButton() != MouseButton.PRIMARY) return;
            clickSound();
            clickMotion(emotionButton);
            SceneManager.switchScene(emotionButton, SceneManager.AppScene.EMOTIONS, getVtsClient());
        });
    }
    private void initAccessories(){
        if (accessoriesButton == null) return;
        accessoriesButton.setOnMouseClicked(event -> {
            if (event.getButton() != MouseButton.PRIMARY) return;
            clickSound();
            clickMotion(accessoriesButton);
            SceneManager.switchScene(accessoriesButton, SceneManager.AppScene.ACCESSORIES, getVtsClient());
        });
    }
    private void initSetting(){
        if (settingButton == null) return;
        settingButton.setOnMouseClicked(event -> {
            if (event.getButton() != MouseButton.PRIMARY) return;
            clickSound();
            clickMotion(settingButton);
            SceneManager.switchScene(settingButton, SceneManager.AppScene.SETTING, getVtsClient());
        });
    }
    private void initLogout() {
        if (logoutButton == null) return;
        logoutButton.setOnMouseClicked(event -> {
            if (event.getButton() != MouseButton.PRIMARY) return;
            try {
                clickSound();

                Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "", ButtonType.OK, ButtonType.CANCEL);
                alert.setTitle("Logout");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to log out?");
                alert.setGraphic(null);

                if (logoutButton.getScene() != null) {
                    alert.initOwner(logoutButton.getScene().getWindow());
                }

                DialogPane pane = alert.getDialogPane();
                pane.setStyle(
                        "-fx-background-color: #ffffff;" +
                                "-fx-padding: 16;"
                );

                if (pane.lookupButton(ButtonType.OK) instanceof Button ok) {
                    ok.setText("Logout");
                    ok.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> clickSound());
                }
                if (pane.lookupButton(ButtonType.CANCEL) instanceof Button cancel) {
                    cancel.setText("Cancel");
                    cancel.addEventFilter(MouseEvent.MOUSE_PRESSED, e -> clickSound());
                }

                alert.setOnShown(e -> {
                    pane.lookupAll(".label").forEach(node -> {
                        if (node instanceof Label label) {
                            label.setStyle(
                                    "-fx-text-fill: #c77987;" +
                                            "-fx-font-size: 14px;" +
                                            "-fx-font-weight: bold;" +
                                            "-fx-font-family: Consolas;"
                            );
                        }
                    });
                    if (pane.lookupButton(ButtonType.OK) instanceof Button ok) {
                        ok.setStyle(
                                "-fx-background-color: #F6E8E5;" +
                                        "-fx-text-fill: #c77987;" +
                                        "-fx-font-family: Consolas;" +
                                        "-fx-font-weight: bold;" +
                                        "-fx-background-radius: 8;" +
                                        "-fx-padding: 6 16;"
                        );
                    }
                    if (pane.lookupButton(ButtonType.CANCEL) instanceof Button cancel) {
                        cancel.setStyle(
                                "-fx-background-color: #F6E8E5;" +
                                        "-fx-text-fill: #c77987;" +
                                        "-fx-font-family: Consolas;" +
                                        "-fx-font-weight: bold;" +
                                        "-fx-background-radius: 8;" +
                                        "-fx-padding: 6 16;"
                        );
                    }
                });

                Optional<ButtonType> result = alert.showAndWait();
                if (result.isPresent() && result.get() == ButtonType.OK) {
                    clickMotion(logoutButton);
                    SceneManager.switchScene(logoutButton, SceneManager.AppScene.LOGIN, getVtsClient());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}