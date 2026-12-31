package com.example.finalproject_test;

import javafx.animation.ScaleTransition;
import javafx.scene.Node;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

import java.net.URL;

public abstract class BaseController {

    protected VTSClient vtsClient;

    public void setVtsClient(VTSClient client) {
        this.vtsClient = client;
        onVTSClientSet();
    }
    public VTSClient getVtsClient() {
        return vtsClient;
    }

    protected void onVTSClientSet() {
    }

    private MediaPlayer clickPlayer;

    public void clickSound() {
        URL resource = getClass().getResource("mp3/ClickSound.mp3");
        if (resource == null) {
            System.out.println("クリック音ファイルが見つかりません: mp3/ClickSound.mp3");
            return;
        }

        if (clickPlayer != null) {
            clickPlayer.stop();
            clickPlayer.dispose();
        }

        Media media = new Media(resource.toExternalForm());
        clickPlayer = new MediaPlayer(media);
        clickPlayer.setVolume(0.8);
        clickPlayer.setOnEndOfMedia(() -> {
            clickPlayer.dispose();
            clickPlayer = null;
        });
        clickPlayer.play();
    }

    public void clickMotion(Node target) {
        if (target == null) return;
        ScaleTransition st = new ScaleTransition(Duration.millis(50), target);
        st.setFromX(1.0);
        st.setFromY(1.0);
        st.setToX(0.96);
        st.setToY(0.96);
        st.setCycleCount(2);
        st.setAutoReverse(true);
        st.play();
    }
    public static double bgmVolume = 0.2;
    public static MediaPlayer bgmPlayer;

    public static void setBgmVolume(double volume) {
        System.out.println("player=" + bgmPlayer + " vol=" + bgmVolume);
        bgmVolume = Math.max(0.0, Math.min(1.0, volume));
        if (bgmPlayer != null) {
            bgmPlayer.setVolume(bgmVolume);
        }
    }

    protected static double getBgmVolume() {
        return bgmVolume;
    }
}