package src.solitaire;

import src.DeckOfCards.CartaInglesa;
import src.Main.Pila;

/**
 * Modela el montículo donde se colocan las cartas
 * que se extraen de Draw pile.
 *
 * @author (Cecilia Curlango Rosas)
 * @version (2025-2)
 */
public class WastePile {
    private Pila<CartaInglesa> cartas;

    public WastePile() {
        cartas = new Pila<>();
    }

    public void addCartas(Pila<CartaInglesa> nuevas) {
        while (!nuevas.isEmpty()){
            cartas.push(nuevas.pop());
        }
    }

    public Pila<CartaInglesa> emptyPile() {
        Pila<CartaInglesa> pile = new Pila<>();
        if (!cartas.isEmpty()) {
            Pila<CartaInglesa> temp =new Pila<>();
            while (!cartas.isEmpty()){
                temp.push(cartas.pop());
            }
            while (!temp.isEmpty()){
                pile.push(temp.pop());
            }
        }
        return pile;
    }

    /**
     * Obtener la última carta sin removerla.
     * @return Carta que está encima. Si está vacía, es null.
     */
    public CartaInglesa verCarta() {
        CartaInglesa regresar = null;
        if (!cartas.isEmpty()) {
            regresar = cartas.peek();
        }
        return regresar;
    }
    public CartaInglesa getCarta() {
        CartaInglesa regresar = null;
        if (!cartas.isEmpty()) {
            regresar = cartas.pop();
        }
        return regresar;
    }

    public boolean hayCartas() {
        return !cartas.isEmpty();
    }

    public void addCarta(CartaInglesa carta){
        cartas.push(carta);
    }
}
