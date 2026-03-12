package src.GUI;

import javafx.scene.Node;
import javafx.scene.layout.HBox;
import src.DeckOfCards.Carta;
import src.Main.SolitaireController;
import src.solitaire.SolitaireGame;

public class WasteView extends HBox {

    private SolitaireController controller;
    private CartaGUI cartaResaltada;


    public WasteView(SolitaireController controller) {
        this.controller = controller;
    }

    public void actualizar(SolitaireGame sg) {
        getChildren().clear();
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

        getChildren().add(wasteGUI);
    }

    public void resaltarCarta(Carta carta) {
        for (Node node : getChildren()) {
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
    }

    public void limpiarResaltado() {
        if (cartaResaltada != null) {
            cartaResaltada.setScaleX(1);
            cartaResaltada.setScaleY(1);
            cartaResaltada = null;
        }
    }

}