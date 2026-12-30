package com.example.finalproject_test;

import com.google.gson.JsonParser;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;
import java.net.URI;

public class LoginController extends BaseController {

    @FXML private Label loginButton, infoLabel;
    @FXML private PasswordField passField;
    @FXML private TextField userNameField;
    private boolean navigated;

    @FXML
    private void initialize() {
        loginButton.setOnMouseClicked(e -> {
            if (e.getButton() == MouseButton.PRIMARY) connectAndLogin();
        });
    }

    private void connectAndLogin() {
        if (!"oyanmaa".equals(userNameField.getText()) || !"pass".equals(passField.getText())) {
            infoLabel.setText("ユーザー名またはパスワードが間違っています");
            return;
        }
        if (!(loginButton.getScene().getWindow() instanceof Stage stage)) return;

        if (vtsClient != null) vtsClient.close();
        navigated = false;
        infoLabel.setText("SteamのVTubeStudioで承認してください");

        try {
            vtsClient = new VTSClient(new URI("ws://localhost:8001")) {
                @Override
                public void onMessage(String msg) {
                    super.onMessage(msg);
                    var data = JsonParser.parseString(msg).getAsJsonObject().getAsJsonObject("data");
                    if (!navigated && data != null && data.has("authenticated") && data.get("authenticated").getAsBoolean()) {
                        navigated = true;
                        Platform.runLater(() -> SceneManager.switchSceneWithStage(stage, SceneManager.AppScene.HOME, this));
                    }
                }
            };
            vtsClient.connect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}