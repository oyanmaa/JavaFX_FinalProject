package com.example.finalproject_test;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.IOException;
import java.net.URL;

public class SceneManager {

    public enum AppScene {
        LOGIN("login.fxml", "VtubeStadioPlugin - Login"),
        HOME("home.fxml", "VtubeStadioPlugin - Home"),
        ACCESSORIES("accessories.fxml", "VtubeStadioPlugin - Accessories"),
        EMOTIONS("emotions.fxml", "VtubeStadioPlugin - Emotion"),
        SETTING("setting.fxml","VtubeStadioPlugin - Setting");

        private final String fxmlName;
        private final String title;

        AppScene(String fxmlName, String title) {
            this.fxmlName = fxmlName;
            this.title = title;
        }

        public String getFxmlName() { return fxmlName; }
        public String getTitle() { return title; }
    }

    public static void switchSceneWithStage(Stage stage, AppScene targetScene, VTSClient client) {
        if (stage == null || targetScene == null) {
            return;
        }

        URL resource = SceneManager.class.getResource(targetScene.getFxmlName());
        if (resource == null) {
            System.err.println("FXMLが見つかりません: " + targetScene.getFxmlName());
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(resource);
            Parent root = loader.load();

            Object controller = loader.getController();
            if (controller instanceof BaseController baseController) {
                baseController.setVtsClient(client);
            }

            Scene scene = stage.getScene();
            if (scene == null) {
                scene = new Scene(root);
                stage.setScene(scene);
            } else {
                scene.setRoot(root);
            }

            stage.setTitle(targetScene.getTitle());
            stage.show();
            System.out.println("画面切り替え完了: " + targetScene.name());

        } catch (IOException e) {
            System.err.println("画面ロード失敗: " + targetScene.getFxmlName());
            e.printStackTrace();
        }
    }
    public static void switchScene(Node sourceNode, AppScene targetScene, VTSClient client) {
        if (sourceNode == null || sourceNode.getScene() == null) {
            return;
        }
        if (sourceNode.getScene().getWindow() instanceof Stage stage) {
            switchSceneWithStage(stage, targetScene, client);
        }
    }
}