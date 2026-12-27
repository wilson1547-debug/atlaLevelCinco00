module com.example.atla {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.atla to javafx.fxml;
    exports com.example.atla;
}