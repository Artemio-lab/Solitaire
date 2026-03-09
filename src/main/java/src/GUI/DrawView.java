package src.GUI;

import javafx.scene.layout.HBox;
import src.Main.SolitaireController;
import src.solitaire.SolitaireGame;

public class DrawView extends HBox {

    private SolitaireController controller;

    public DrawView(SolitaireController controller) {
        this.controller = controller;
    }

    public void actualizar(SolitaireGame sg) {
        getChildren().clear();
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

        getChildren().add(drawGUI);
    }
}