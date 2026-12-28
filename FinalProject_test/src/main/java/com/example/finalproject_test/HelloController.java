package com.example.finalproject_test;

import javafx.animation.ScaleTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class HelloController {
    @FXML
    private Label backLabel;

    @FXML
    public void initialize() {
        if (backLabel != null) {
            backLabel.setOnMouseClicked(event -> {
                ScaleTransition st = new ScaleTransition(Duration.millis(80), backLabel);
                st.setFromX(1.0);
                st.setFromY(1.0);
                st.setToX(0.96);
                st.setToY(0.96);
                st.setCycleCount(2);
                st.setAutoReverse(true);
                st.setOnFinished(e -> {
                    // 画面遷移などの処理
//                    SceneManager.backToPrevious(event, this.vtsClient);
                });
                st.play();
            });
        }
    }
}