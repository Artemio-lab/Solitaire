package src.GUI;

import javafx.scene.layout.HBox;
import src.Main.SolitaireController;
import src.solitaire.FoundationDeck;

import java.util.ArrayList;

public class FoundationView extends HBox {

    private SolitaireController controller;

    public FoundationView(SolitaireController controller) {
        this.controller = controller;
        setSpacing(15);
    }

    public void actualizar(ArrayList<FoundationDeck> foundationDecks) {
        getChildren().clear();
        for (FoundationDeck foundationDeck : foundationDecks) {
            CartaGUI cartaGUI;
            if (foundationDeck.getUltimaCarta() != null) {
                cartaGUI = new CartaGUI(foundationDeck.getUltimaCarta());
            } else {
                cartaGUI = new CartaGUI();
            }
            cartaGUI.setOnMouseClicked(e ->
                    controller.clickFoundation()
            );

            getChildren().add(cartaGUI);
        }
    }
}