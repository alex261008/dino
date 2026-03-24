module com.example.ginogame {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.ginogame to javafx.fxml;
    exports com.example.ginogame;
}