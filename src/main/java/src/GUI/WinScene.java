package src.GUI;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * Solo muestra una escena de ganador
 *
 * @author Artemio Hernandez Villalobos
 * @version 2026
 */

public class WinScene {

    private Scene scene;

    public WinScene(Stage stage) {

        Text titulo = new Text("¡GANASTE!");
        titulo.setFont(Font.font("Arial", 100));
        titulo.setFill(Color.GOLD);


        Button btnSalir = new Button("Salir");
        btnSalir.setPrefWidth(200);
        btnSalir.setOnAction(e -> stage.close());

        VBox root = new VBox(30, titulo,btnSalir);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: darkgreen;");

        scene = new Scene(root, 900, 600);
    }

    public Scene getScene() {
        return scene;
    }
}
