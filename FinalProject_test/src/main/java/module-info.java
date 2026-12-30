module com.example.finalproject_test {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires com.google.gson;
    requires org.java_websocket;

    opens com.example.finalproject_test to javafx.fxml, com.google.gson;
    exports com.example.finalproject_test;
}