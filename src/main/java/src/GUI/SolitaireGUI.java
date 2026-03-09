package src.GUI;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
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

    private CartaGUI cartaResaltada;

    public SolitaireGUI(Stage stage, SolitaireGame game, SolitaireController controller) {

        this.stage = stage;
        this.sg = game;
        this.controller = controller;

        setStyle("-fx-background-color: darkgreen;");
        setAlignment(Pos.TOP_CENTER);
        setSpacing(15);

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
                drawView
        );

        Button undo = new Button("Undo");
        undo.setOnAction(e -> {
            sg.undo();
            actualizarGrafico();
        });

        topTableau.getChildren().add(undo);
    }

    public void actualizarGrafico() {
        actualizarTop();
        centerTableau.actualizarTableau(sg.getTableau());
    }

    public void resaltarCarta(Carta carta) {

        limpiarResaltado();

        for (Node node : topTableau.getChildren()) {

            if (node instanceof CartaGUI cartaGUI) {

                if (cartaGUI.getCarta() == carta) {

                    cartaResaltada = cartaGUI;

                    cartaGUI.setScaleX(1.15);
                    cartaGUI.setScaleY(1.15);

                    cartaGUI.toFront();
                    break;
                }
            }
        }

        centerTableau.resaltarCarta(carta);
    }

    public void limpiarResaltado() {

        if (cartaResaltada != null) {

            cartaResaltada.setScaleX(1);
            cartaResaltada.setScaleY(1);

            cartaResaltada = null;
        }

        centerTableau.limpiarResaltado();
    }

    public Stage getStage() {
        return stage;
    }
}