package src.GUI;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import src.DeckOfCards.Carta;
import src.Main.SolitaireController;
import src.solitaire.FoundationDeck;
import src.solitaire.SolitaireGame;

import java.util.ArrayList;

/**
 * Contiene todos los comandos y conexiones para lo grafico.
 *
 * @author Artemio Hernandez Villalobos
 * @version 2026
 */

public class SolitaireGUI extends VBox {

    private Stage stage;
    private CenterTableau centerTableau;
    private SolitaireGame sg;
    private SolitaireController controller;

    private HBox topTableau;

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

        Label titulo = new Label("Solitario");
        titulo.setStyle(
                "-fx-font-size: 50px;" +
                        "-fx-text-fill: #FFD700;" +
                        "-fx-padding: 50px;"+
                        "-fx-font-family: Arial;"+
                        "-fx-font-weight: bold;"
        );

        actualizarGrafico();

        getChildren().addAll(titulo, topTableau, centerTableau);
    }

    //Actualiza la parte donde esta el foundation, el waste y el draw
    public void actualizarTop() {
        topTableau.getChildren().clear();
        ArrayList<FoundationDeck> foundationDecks = sg.getFoundation();
        for (int i = 0; i < foundationDecks.size(); i++) {

            FoundationDeck foundationDeck = foundationDecks.get(i);
            CartaGUI cartaGUI;
            if (foundationDeck.getUltimaCarta() != null) {
                cartaGUI = new CartaGUI(foundationDeck.getUltimaCarta());
            } else {
                cartaGUI = new CartaGUI();
            }
            cartaGUI.setOnMouseClicked(e ->
                    controller.clickFoundation()
            );

            topTableau.getChildren().add(cartaGUI);
        }
        CartaGUI wasteGUI;

        if (sg.getWastePile().verCarta() != null) {
            wasteGUI = new CartaGUI(sg.getWastePile().verCarta());
            wasteGUI.setOnMouseClicked(e ->
                    controller.clickWaste(sg.getWastePile().verCarta())
            );
        } else {
            wasteGUI = new CartaGUI();
            wasteGUI.setDisable(true);
        }
        topTableau.getChildren().add(wasteGUI);
        CartaGUI drawGUI = new CartaGUI();

        if (sg.getDrawPile().verCarta() != null) {
            drawGUI.setCarta(sg.getDrawPile().verCarta());
            drawGUI.setOnMouseClicked(e ->
                    controller.drawCards()
            );
        } else {
            drawGUI.setOnMouseClicked(e ->
                    controller.reloadDrawPile()
            );
        }
        topTableau.getChildren().add(drawGUI);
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

    public Stage getStage(){
        return stage;
    }
}
