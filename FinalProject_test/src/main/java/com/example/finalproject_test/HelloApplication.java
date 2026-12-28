package com.example.finalproject_test;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class HelloApplication extends Application {
    // 途中で止まらないようフィールドに保持
    private MediaPlayer bgmPlayer;

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hotkey.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();

        // アプリ起動と同時にBGMを再生
        playBgm();
    }

    private void playBgm() {
        URL resource = getClass().getResource("bgm.mp3");
        if (resource == null) {
            System.out.println("BGMファイルが見つかりません");
            return;
        }

        Media media = new Media(resource.toExternalForm());
        bgmPlayer = new MediaPlayer(media);
        bgmPlayer.setCycleCount(MediaPlayer.INDEFINITE); // 無限ループ
        bgmPlayer.setVolume(0.2); // 音量（0.0〜1.0）
        bgmPlayer.play();
    }

    public static void main(String[] args) {
        launch();
    }
}