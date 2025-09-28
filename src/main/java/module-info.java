module com.example.stackpane {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    opens com.example.stackpane to javafx.fxml;
    exports com.example.stackpane;
}