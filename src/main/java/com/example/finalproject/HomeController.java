package com.example.finalproject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.util.Optional;
import javafx.scene.control.Alert.AlertType;

public class HomeController extends BaseController {
    @FXML
    private Label statusLabel;
    @Override
    protected void onVTSClientSet() {
        System.out.println("HomeController: VTSClient を受け取りました！");
        if (statusLabel != null && this.vtsClient != null) {
            statusLabel.setText("VTS接続済み");
        }
    }
    @FXML
    private void onBackClick(ActionEvent event) {

        Alert alert = new Alert(AlertType.WARNING, "実行確認；", ButtonType.OK, ButtonType.CANCEL);
        alert.setTitle("容量オーバー警告");
        alert.setHeaderText("ファイルのサイズが10MBを超えています");
        alert.setContentText("容量オーバーですが実行しますか？");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isEmpty() || result.get() == ButtonType.CANCEL) {
            return;
        }else{
            SceneManager.backToPrevious(event, this.vtsClient);
        }




    }
    @FXML
    private void onAccessoriesClick(ActionEvent event) {
        SceneManager.switchScene(event, SceneManager.AppScene.CLOTHING_ACCESSORY, this.vtsClient);
    }
    @FXML
    private void onEmotionClick(ActionEvent event) {
        SceneManager.switchScene(event, SceneManager.AppScene.EXPRESSION, this.vtsClient);
    }
}