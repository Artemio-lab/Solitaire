package src.DeckOfCards;
/**
 * Write a description of class Mazo here.
 *
 * @author (Cecilia Curlango Rosas)
 * @version (2025-2)
 */
import src.Main.Pila;

import java.util.ArrayList;
import java.util.Collections;

public class Mazo {
    private Pila<CartaInglesa> cartas = new Pila<>();

    public Mazo() {
        llenar(); // crea todas las cartas, excluyendo Jokers
        mezclar();
    }

    /**
     * Obtiene todas las cartas del mazo.
     * @return
     */
    public Pila<CartaInglesa> getCartas() {
        return cartas;
    }

    public CartaInglesa obtenerUnaCarta() {
        if (!cartas.isEmpty()) {
            return cartas.pop();
        }
        return null;
    }
    private void mezclar() {
        ArrayList<CartaInglesa> cartasS = new ArrayList<>();
        while(!cartas.isEmpty()){
            cartasS.add(cartas.pop());
        }
        Collections.shuffle(cartasS);
        while (!cartasS.isEmpty()){
            cartas.push(cartasS.removeFirst());
        }
    }

    private void llenar() {
        for (int i = 2; i <=14 ; i++) {
            for (Palo palo : Palo.values()) {
                CartaInglesa c = new CartaInglesa(i,palo, palo.getColor());
                cartas.push(c);
            }
        }
    }

    public void ordenar() {
        ArrayList<CartaInglesa> cartasS = new ArrayList<>();
        while(!cartas.isEmpty()){
            cartasS.add(cartas.pop());
        }
        Collections.sort(cartasS);
        while (!cartasS.isEmpty()){
            cartas.push(cartasS.removeFirst());
        }
    }
}
