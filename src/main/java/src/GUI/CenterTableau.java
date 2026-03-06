package src.GUI;

import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import src.DeckOfCards.Carta;
import src.Main.SolitaireController;
import src.solitaire.TableauDeck;

import java.util.ArrayList;

/**
 * Contiene el gráfico del centro del tablero,
 * como serían las cartas del tablero
 *
 * @author Artemio Hernandez Villalobos
 * @version 2026
 */

public class CenterTableau extends HBox {

    private ArrayList<TableauDeckGUI> tableauDeckGUIs;
    private SolitaireController controller;

    public CenterTableau(ArrayList<TableauDeck> tableauDecks, SolitaireController controller) {

        this.controller = controller;
        this.tableauDeckGUIs = new ArrayList<>();

        setAlignment(Pos.CENTER);
        setSpacing(20);

        inicializarDecks(tableauDecks);

        getChildren().addAll(tableauDeckGUIs);
    }

    private void inicializarDecks(ArrayList<TableauDeck> tableauDecks) {
        for (int i = 0; i < tableauDecks.size(); i++) {
            TableauDeckGUI deckGUI =
                    new TableauDeckGUI(tableauDecks.get(i), controller, i);
            tableauDeckGUIs.add(deckGUI);
        }
    }

    public void actualizarTableau(ArrayList<TableauDeck> tableauDecks) {
        for (int i = 0; i < tableauDecks.size(); i++) {
            tableauDeckGUIs.get(i).actualizarTablero(tableauDecks.get(i));
        }
    }

    public void resaltarCarta(Carta carta) {
        for (TableauDeckGUI deck : tableauDeckGUIs) {
            deck.resaltarCarta(carta);
        }
    }

    public void limpiarResaltado() {
        for (TableauDeckGUI deck : tableauDeckGUIs) {
            deck.limpiarResaltado();
        }
    }
}
