package src.solitaire;

import src.DeckOfCards.CartaInglesa;
import src.DeckOfCards.Palo;
import src.Main.Pila;

import java.util.ArrayList;
/**
 * Juego de solitario.
 *
 * @author (Cecilia Curlango Rosas)
 * @version (2025-2)
 */
public class SolitaireGame {
    ArrayList<TableauDeck> tableau = new ArrayList<>();
    ArrayList<FoundationDeck> foundation = new ArrayList<>();
    FoundationDeck lastFoundationUpdated;
    DrawPile drawPile;
    WastePile wastePile;
    private Pila<Registro> registroMov;

    public SolitaireGame() {
        registroMov=new Pila<>(600);
        drawPile = new DrawPile();
        wastePile = new WastePile();
        createTableaux();
        createFoundations();
        wastePile.addCartas(drawPile.retirarCartas());
    }

    /**
     * Move cards from Waste pile to Draw Pile.
     */
    public void reloadDrawPile() {
        Pila<CartaInglesa> cards = wastePile.emptyPile();
        drawPile.recargar(cards);
        if(!cards.isEmpty()) {
            ArrayList<CartaInglesa> lista = new ArrayList<>();
            while(!cards.isEmpty()){
                lista.add(cards.pop());
            }
            registroMov.push(Registro.recargar(lista));
        }
    }

    /**
     * Move cards from Draw pile to Waste Pile.
     */
    public void drawCards() {
        CartaInglesa card = drawPile.getCarta();
        if (card != null) {
            card.makeFaceUp();
            wastePile.addCarta(card);
            registroMov.push(Registro.draw());
        }
    }

    /**
     * Tomar la carta del Waste pile y ponerla en el tableau
     *
     * @param tableauDestino donde se coloca la carta
     * @return true si se pudo hacer el movimiento, false si no
     */
    public boolean moveWasteToTableau(int tableauDestino) {
        boolean movimientoRealizado = false;
        TableauDeck destino = tableau.get(tableauDestino - 1);
        if (moveWasteToTableau(destino)) {
            movimientoRealizado = true;
            registroMov.push(Registro.wasteToTableau(tableauDestino-1));
        }
        return movimientoRealizado;
    }

    /**
     * Tomar varias cartas del Tableau fuente y colocarlas en el
     * Tableau destino.
     *
     * @param tableauFuente  de donde se toma la carta (1-7)
     * @param tableauDestino donde se coloca la carta (1-7)
     * @return true si se pudo hacer el movimiento, false si no
     */
    public boolean moveTableauToTableau(int tableauFuente, int tableauDestino) {
        boolean movimientoRealizado = false;
        TableauDeck fuente = tableau.get(tableauFuente - 1);
        if (!fuente.isEmpty()) {
            TableauDeck destino = tableau.get(tableauDestino - 1);

            int valorQueDebeTenerLaCartaInicialDeLaFuente;
            CartaInglesa cartaUltimaDelDestino; // aqui se coloca la fuente
            if (!destino.isEmpty()) {
                // si hay cartas en el destino, la ultima y primer debe concordar
                cartaUltimaDelDestino = destino.verUltimaCarta();
                valorQueDebeTenerLaCartaInicialDeLaFuente = cartaUltimaDelDestino.getValor() - 1;
            } else {
                // si el destino está vacío, solo puede colocar rey
                valorQueDebeTenerLaCartaInicialDeLaFuente = 13;
            }
            // ver que carta es la del inicio del bloque
            CartaInglesa cartaInicialDePrueba = fuente.viewCardStartingAt(valorQueDebeTenerLaCartaInicialDeLaFuente);
            if (cartaInicialDePrueba != null && destino.sePuedeAgregarCarta(cartaInicialDePrueba)) {
                ArrayList<CartaInglesa> cartas = fuente.removeStartingAt(valorQueDebeTenerLaCartaInicialDeLaFuente);
                if (destino.agregarBloqueDeCartas(cartas)) {
                    boolean voltearUltima = false;
                    if (!fuente.isEmpty()) {
                        // Voltear la carta que se destapa en el Tableau
                        CartaInglesa ultima = fuente.verUltimaCarta();
                        if (!ultima.isFaceup()) {
                            ultima.makeFaceUp();
                            voltearUltima = true;
                        }

                    }
                    registroMov.push(Registro.tableauToTableau(tableauFuente-1,tableauDestino-1, cartas, voltearUltima));
                    movimientoRealizado = true;
                }
            }

        }


        return movimientoRealizado;
    }


    /**
     * Tomar la carta de Tableau y colocarla en el Foundation.
     *
     * @param numero de tableau donde se moverá la carta (1-7)
     * @return true si se pudo move la carta, false si no
     */
    public boolean moveTableauToFoundation(int numero) {
        boolean movimientoRealizado = false;

        TableauDeck fuente = tableau.get(numero - 1);
        if (!fuente.isEmpty()) {
            CartaInglesa ultimaCarta = fuente.verUltimaCarta();
            if (ultimaCarta != null && ultimaCarta.isFaceup()) {
                CartaInglesa carta = fuente.removerUltimaCarta();
                if (moveCartaToFoundation(carta)) {
                    int foundationIdx = carta.getPalo().ordinal();
                    registroMov.push(Registro.tableauToFoundation(numero - 1, foundationIdx, false));
                    movimientoRealizado = true;
                } else {
                    fuente.agregarCarta(carta);
                }
            }
        }
        return movimientoRealizado;
    }

    /**
     * Tomar la carta de Waste y colocarla en el Tableau.
     *
     * @param tableau donde se moverá la carta
     * @return true si se pudo move la carta, false si no
     */
    public boolean moveWasteToTableau(TableauDeck tableau) {
        boolean movimientoRealizado = false;

        CartaInglesa carta = wastePile.verCarta();
        if (moveCartaToTableau(carta, tableau)) {
            // si es movimiento válido, elimina la carta de la pila
            carta = wastePile.getCarta();
            movimientoRealizado = true;
        }
        return movimientoRealizado;
    }

    /**
     * Tomar una carta de Waste y ponerla en una de las Foundations.
     *
     * @return true si se pudo hacer el movimiento.
     */
    public boolean moveWasteToFoundation() {
        boolean movimientoRealizado = false;

        CartaInglesa carta = wastePile.verCarta();
        if (moveCartaToFoundation(carta)) {
            // si es movimiento válido, elimina la carta de la pila
            carta = wastePile.getCarta();
            int foundationIdx = carta.getPalo().ordinal();
            registroMov.push(Registro.wasteToFoundation(foundationIdx));
            movimientoRealizado = true;
        }
        return movimientoRealizado;
    }

    /**
     * Coloca la carta recibida en el Tableau recibido.
     *
     * @param carta   a colocar
     * @param destino Tableau que recibe la carta.
     * @return true si se pudo hacer el movimiento, false si no
     */
    private boolean moveCartaToTableau(CartaInglesa carta, TableauDeck destino) {
        return destino.agregarCarta(carta);
    }

    /**
     * Coloca la carta recibida en el Foundation correspondiente.
     *
     * @param carta a colocar
     * @return true si se pudo hacer el movimiento, false si no.
     */
    private boolean moveCartaToFoundation(CartaInglesa carta) {
        int cualFoundation = carta.getPalo().ordinal();
        FoundationDeck destino = foundation.get(cualFoundation);
        lastFoundationUpdated = destino;
        return destino.agregarCarta(carta);
    }

    /**
     * Determina si se terminó el juego. El juego se
     * termina cuando todas las cartas están en Foundation
     *
     * @return true si se terminó el juego
     */
    public boolean isGameOver() {
        boolean gameOver = true;
        for (FoundationDeck foundation : foundation) {
            if (foundation.estaVacio()) {
                gameOver = false;
            } else {
                CartaInglesa ultimaCarta = foundation.getUltimaCarta();
                // si la última carta no es rey, no se ha terminado
                if (ultimaCarta.getValor() != 13) {
                    gameOver = false;
                }
            }
        }
        return gameOver;
    }

    private void createFoundations() {
        for (Palo palo : Palo.values()) {
            foundation.add(new FoundationDeck(palo));
        }
    }

    private void createTableaux() {
        for (int i = 0; i < 7; i++) {
            TableauDeck tableauDeck = new TableauDeck();
            tableauDeck.inicializar(drawPile.getCartasArrayList(i + 1));
            tableau.add(tableauDeck);
        }
    }

    public DrawPile getDrawPile() {
        return drawPile;
    }

    public ArrayList<TableauDeck> getTableau() {
        return tableau;
    }

    public WastePile getWastePile() {
        return wastePile;
    }

    public FoundationDeck getLastFoundationUpdated() {
        return lastFoundationUpdated;
    }

    public ArrayList<FoundationDeck> getFoundation() {
        return foundation;
    }

    public void undo() {
        if (registroMov.isEmpty()) return;
        Registro estado = registroMov.pop();
        switch (estado.getTipo()) {
            case DRAW:
                CartaInglesa carta = wastePile.getCarta();
                if(carta!=null) {
                    carta.makeFaceDown();
                    drawPile.agregarCarta(carta);
                }
                break;
            case RECARGA:
                ArrayList<CartaInglesa> cartas = estado.getCartasBloque();
                for(int i = cartas.size() - 1; i >= 0; i--) {
                    CartaInglesa c = drawPile.getCarta();
                    if(c != null){
                        c.makeFaceUp();
                        wastePile.addCarta(c);
                    }
                }
                break;
            case WASTE_TO_TABLEAU:
                TableauDeck tabla = tableau.get(estado.getDestino());
                CartaInglesa top = tabla.removerUltimaCarta();
                wastePile.addCarta(top);
                break;
            case WASTE_TO_FOUNDATION:
                FoundationDeck fnd = foundation.get(estado.getDestino());
                CartaInglesa cartaFnd = fnd.removerUltimaCarta();
                wastePile.addCarta(cartaFnd);
                break;
            case TABLEAU_TO_TABLEAU:
                TableauDeck src = tableau.get(estado.getOrigen());
                TableauDeck dst = tableau.get(estado.getDestino());
                ArrayList<CartaInglesa> bloque = estado.getCartasBloque();
                for(int i = 0; i < bloque.size(); i++){
                    dst.removerUltimaCartaSinVoltear();
                }
                if (estado.isVoltearUltima() && !src.isEmpty()) {
                    src.verUltimaCarta().makeFaceDown();
                }
                src.agregarBloqueDirecto(bloque);
                break;
            case TABLEAU_TO_FOUNDATION:
                TableauDeck t = tableau.get(estado.getOrigen());
                FoundationDeck f = foundation.get(estado.getDestino());
                CartaInglesa c = f.removerUltimaCarta();
                t.agregarCartaDirecto(c, true);
                if (estado.isVoltearUltima() && !t.isEmpty()) {
                    t.verUltimaCarta().makeFaceDown();
                }
                break;
        }
    }
}
