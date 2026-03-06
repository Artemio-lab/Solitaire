package src.Main;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.awt.*;

public class SolitaireTests extends Application {

    public void start(Stage stage){
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = (int) screenSize.getWidth();
        int screenHeight = (int) screenSize.getHeight();
        SolitaireController config = new SolitaireController(stage);
        Scene scene = new Scene(config.getView());
        stage.setScene(scene);
        stage.setTitle("Solitario");
        stage.setWidth(screenWidth);
        stage.setHeight(screenHeight);
        stage.show();
    }

    public static void main(String[] args){launch();}
}
