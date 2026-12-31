package com.example.finalproject_test;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class VtubeStadioPluginApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(VtubeStadioPluginApp.class.getResource("login.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
        playBgm();
    }

    private final String[] bgmList = {
            "mp3/sweet_candy.mp3",
            "mp3/twilight.mp3",
            "mp3/ohirusugi.mp3",
            "mp3/tokimeki.mp3",
            "mp3/yumemigogoti.mp3",
            "mp3/hokkorihitotoki.mp3",
            "mp3/yumenosekai.mp3"
    };
    private int bgmIndex = 0;

    private void playBgm() {
        URL resource = getClass().getResource(bgmList[bgmIndex]);
        if (resource == null) {
            System.out.println("BGMファイルが見つかりません: " + bgmList[bgmIndex]);
            return;
        }

        if (BaseController.bgmPlayer != null) {
            BaseController.bgmPlayer.dispose();
        }

        Media media = new Media(resource.toExternalForm());
        MediaPlayer player = new MediaPlayer(media);
        BaseController.bgmPlayer = player;
        player.setVolume(BaseController.getBgmVolume());
        player.setOnEndOfMedia(() -> {
            bgmIndex = (bgmIndex + 1) % bgmList.length;
            playBgm();
        });
        player.play();
    }

    public static void main(String[] args) {
        launch();
    }
}