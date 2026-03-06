module com.example.solitario {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.smartcardio;


    opens src.Main to javafx.fxml;
    exports src.GUI;
    opens src.GUI to javafx.fxml;
    exports src.Main;
}