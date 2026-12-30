package com.example.finalproject_test;

import com.google.gson.JsonParser;
import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.net.URI;

public class LoginController extends BaseController {

    @FXML private Label loginButton, infoLabel;
    @FXML private PasswordField passField;
    @FXML private TextField userNameField;
    private boolean navigated;

    @FXML
    private void initialize() {
        if (loginButton == null) return;

        loginButton.setOnMouseClicked(event -> {
            if (event.getButton() != MouseButton.PRIMARY) return;

            clickSound();

            ScaleTransition st = new ScaleTransition(Duration.millis(50), loginButton);
            st.setFromX(1.0);
            st.setFromY(1.0);
            st.setToX(0.96);
            st.setToY(0.96);
            st.setCycleCount(2);
            st.setAutoReverse(true);
            st.play();

            connectAndLogin();
        });
    }

    private void connectAndLogin() {

        String user = userNameField.getText();
        String pass = passField.getText();

        if (user.isEmpty() || pass.isEmpty()) {
            infoLabel.setText("ユーザー名とパスワードを入力してください");
            return;
        }
        if(!user.equals("oyanmaa") || !pass.equals("pass")) {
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