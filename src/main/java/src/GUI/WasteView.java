package src.GUI;

import javafx.scene.layout.HBox;
import src.Main.SolitaireController;
import src.solitaire.SolitaireGame;

public class WasteView extends HBox {

    private SolitaireController controller;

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
}