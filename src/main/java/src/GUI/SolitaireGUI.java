package src.GUI;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import src.DeckOfCards.Carta;
import src.Main.SolitaireController;
import src.solitaire.SolitaireGame;

public class SolitaireGUI extends VBox {

    private Stage stage;
    private CenterTableau centerTableau;
    private SolitaireGame sg;
    private SolitaireController controller;

    private HBox topTableau;

    private FoundationView foundationView;
    private WasteView wasteView;
    private DrawView drawView;
    private Button undo;

    private CartaGUI cartaResaltada;

    public SolitaireGUI(Stage stage, SolitaireGame game, SolitaireController controller) {

        this.stage = stage;
        this.sg = game;
        this.controller = controller;

        setStyle("-fx-background-color: darkgreen;");
        setAlignment(Pos.TOP_CENTER);
        setSpacing(15);

        Image image = new Image("/unduIcon.jpg");
        ImageView imageView = new ImageView(image);

        imageView.setFitWidth(30);
        imageView.setFitHeight(30);


        undo = new Button("Undo");
        undo.setOnAction(e -> {
            controller.undoButton();
        });
        undo.setGraphic(imageView);

        centerTableau = new CenterTableau(sg.getTableau(), controller);

        topTableau = new HBox();
        topTableau.setAlignment(Pos.CENTER);
        topTableau.setSpacing(15);

        foundationView = new FoundationView(controller);
        wasteView = new WasteView(controller);
        drawView = new DrawView(controller);

        Label titulo = new Label("Solitario");
        titulo.setStyle(
                "-fx-font-size: 50px;" +
                        "-fx-text-fill: #FFD700;" +
                        "-fx-padding: 50px;" +
                        "-fx-font-family: Arial;" +
                        "-fx-font-weight: bold;"
        );

        actualizarGrafico();

        getChildren().addAll(titulo, topTableau, centerTableau);
    }

    public void actualizarTop() {
        topTableau.getChildren().clear();
        foundationView.actualizar(sg.getFoundation());
        wasteView.actualizar(sg);
        drawView.actualizar(sg);
        topTableau.getChildren().addAll(
                foundationView,
                wasteView,
                drawView,
                undo
        );
    }

    public void actualizarGrafico() {
        actualizarTop();
        centerTableau.actualizarTableau(sg.getTableau());
    }

    public void resaltarCarta(Carta carta) {
        wasteView.resaltarCarta(carta);
        centerTableau.resaltarCarta(carta);
    }

    public void limpiarResaltado() {
        wasteView.limpiarResaltado();
        centerTableau.limpiarResaltado();
    }

    public Stage getStage() {
        return stage;
    }
}