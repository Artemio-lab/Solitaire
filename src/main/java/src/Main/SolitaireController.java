package src.Main;

import javafx.stage.Stage;
import src.DeckOfCards.Carta;
import src.GUI.SolitaireGUI;
import src.GUI.WinScene;
import src.solitaire.SolitaireGame;

/**
 * Junta lo grafico con la logica.
 *
 * @author Artemio Hernandez Villalobos
 * @version 2026
 */

public class SolitaireController {

    private SolitaireGame game;
    private SolitaireGUI view;

    private Carta cartaSeleccionada;

    private enum OrigenTipo {
        TABLEAU,
        WASTE
    }

    private OrigenTipo tipoOrigen = null;
    private int indiceOrigenSeleccionado = -1;

    public SolitaireController(Stage stage) {
        game = new SolitaireGame();
        view = new SolitaireGUI(stage, game, this);
    }

    public SolitaireGUI getView() {
        return view;
    }

    //Si se hace clic en una carta del tablero para destino, manda a llamar el metodo procesarMovimiento
    public void clickTableau(int indiceTableauGUI, Carta carta) {
        //si no hay carta seleccionada, selecciona una
        if (cartaSeleccionada == null &&  carta!=null) {
            cartaSeleccionada = carta;
            tipoOrigen = OrigenTipo.TABLEAU;
            indiceOrigenSeleccionado = indiceTableauGUI;

            view.resaltarCarta(carta);


            return;
        }
        procesarMovimiento(indiceTableauGUI);
    }

    //Si se da click en waste como destino, entonces limpia la seleccion, si es como origen la resalta
    public void clickWaste(Carta carta) {
        //si no hay carta seleccionada, selecciona una
        if (cartaSeleccionada == null) {

            cartaSeleccionada = carta;
            tipoOrigen = OrigenTipo.WASTE;

            view.resaltarCarta(carta);
            return;
        }
        limpiarSeleccion();
    }

    //Metodo cuando se interactua con foundation
    public void clickFoundation() {
        //si se selecciona y no hay carta seleccionada, entonces se devuelve
        if (cartaSeleccionada == null) {
            return;
        }
        //con el siguiente booleano verifica si se pudo meter la carta
        boolean movido = false;
        if (tipoOrigen == OrigenTipo.TABLEAU && indiceOrigenSeleccionado >= 0) {
            movido = game.moveTableauToFoundation(indiceOrigenSeleccionado + 1);
        } else if (tipoOrigen == OrigenTipo.WASTE) {
            movido = game.moveWasteToFoundation();
        }
        //si la carta si se pudo mover actualiza el grafico
        if (movido) {
            view.actualizarGrafico();
        }
        limpiarSeleccion();
    }
    //Metodo que ejectuta el boton undo
    public void undoButton(){
        game.undo();
        view.actualizarGrafico();
    }

    //verifica si el movimiento es posible
    private void procesarMovimiento(int indiceDestinoGUI) {
        if (tipoOrigen == OrigenTipo.TABLEAU && indiceOrigenSeleccionado < 0) {
            limpiarSeleccion();
            return;
        }
        //primero verifica si el origen es el tableau, si es cierto entonces
        //verifica si el destino es diferente a la seleccion, si es diferente entonces lo mueve
        //si no es tableau entonces es waste y mueve la carta al destino
        boolean movido = false;
        if (tipoOrigen == OrigenTipo.TABLEAU) {
            if (indiceOrigenSeleccionado != indiceDestinoGUI) {
                movido = game.moveTableauToTableau(
                        indiceOrigenSeleccionado + 1,
                        indiceDestinoGUI + 1
                );
            }
        } else if (tipoOrigen == OrigenTipo.WASTE) {
            movido = game.moveWasteToTableau(indiceDestinoGUI + 1);
        }
        //si la carta si se pudo mover actualiza el grafico
        if (movido) {
            view.actualizarGrafico();
        }
        limpiarSeleccion();
    }
    //redibuja el gráfico para el draw
    public void drawCards() {
        game.drawCards();
        view.actualizarGrafico();
    }

    //redibuja el gráfico para el draw pile
    public void reloadDrawPile() {
        game.reloadDrawPile();
        view.actualizarGrafico();
    }

    //limpia el resaltado y verifica siempre si después de cada movimiento termino el juego
    private void limpiarSeleccion() {
        cartaSeleccionada = null;
        tipoOrigen = null;
        indiceOrigenSeleccionado = -1;
        view.limpiarResaltado();
        if(game.isGameOver()) {
            WinScene win = new WinScene(view.getStage());
            view.getStage().setScene(win.getScene());
        }
    }
}
