package src.GUI;

import javafx.scene.Node;
import javafx.scene.layout.VBox;
import src.DeckOfCards.CartaInglesa;
import src.Main.Pila;
import src.Main.SolitaireController;
import src.DeckOfCards.Carta;
import src.solitaire.TableauDeck;

/**
 * Dibuja las cartas de forma vertical como columnas
 *
 * @author Artemio Hernandez Villalobos
 * @version 2026
 */

public class TableauDeckGUI extends VBox {

    private SolitaireController controller;
    private int columnIndex;
    private CartaGUI cartaResaltada;

    public TableauDeckGUI(TableauDeck tableau, SolitaireController controller, int columnIndex) {
        this.controller = controller;
        this.columnIndex = columnIndex;
        setSpacing(-110);
        actualizarTablero(tableau);
    }

    public void limpiar() {
        getChildren().clear();
    }

    public void actualizarTablero(TableauDeck tableau) {
        limpiar();
        if (!tableau.isEmpty()) {
            for (int fila = 0; fila < tableau.getCards().size(); fila++) {
                Carta carta = tableau.getCards().get(fila);
                CartaGUI cartaGUI = new CartaGUI(carta);
                cartaGUI.setOnMouseClicked(e ->
                        controller.clickTableau(columnIndex, carta)
                );
                getChildren().add(cartaGUI);
            }
        } else {

            CartaGUI vacia = new CartaGUI();
            vacia.setOnMouseClicked(e ->
                    controller.clickTableau(columnIndex,null)
            );
            getChildren().add(vacia);
        }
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
