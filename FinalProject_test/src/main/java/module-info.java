module com.example.finalproject_test {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.finalproject_test to javafx.fxml;
    exports com.example.finalproject_test;
}