package src.solitaire;

import src.DeckOfCards.CartaInglesa;
import src.DeckOfCards.Mazo;
import src.Main.Pila;

import java.util.ArrayList;

/**
 * Modela un mazo de cartas de solitario.
 * @author Cecilia Curlango
 * @version 2025
 */
public class DrawPile {
    private Pila<CartaInglesa> cartas;
    private int cuantasCartasSeEntregan = 1;

    public DrawPile() {
        Mazo mazo = new Mazo();
        cartas = mazo.getCartas();
        setCuantasCartasSeEntregan(1);
    }

    /**
     * Establece cuantas cartas se sacan cada vez.
     * Puede ser 1 o 3 normalmente.
     * @param cuantasCartasSeEntregan
     */
    public void setCuantasCartasSeEntregan(int cuantasCartasSeEntregan) {
        this.cuantasCartasSeEntregan = cuantasCartasSeEntregan;
    }

    /**
     * Regresa la cantidad de cartas que se sacan cada vez.
     * @return cantidad de cartas que se entregan
     */
    public int getCuantasCartasSeEntregan() {
        return cuantasCartasSeEntregan;
    }

    /**
     * Retirar una cantidad de cartas. Este método se utiliza al inicio
     * de una partida para cargar las cartas de los tableaus.
     * Si se tratan de remover más cartas de las que hay,
     * se provocará un error.
     * @param cantidad de cartas que se quieren a retirar
     * @return cartas retiradas
     */
    public Pila<CartaInglesa> getCartas(int cantidad) {
        Pila<CartaInglesa> retiradas = new Pila<>();
        for (int i = 0; i < cantidad; i++) {
            retiradas.push(cartas.pop());
        }
        return retiradas;
    }

    public void agregarCarta(CartaInglesa carta){
        cartas.push(carta);
    }

    public ArrayList<CartaInglesa> getCartasArrayList(int cantidad) {
        ArrayList<CartaInglesa> retiradas = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            retiradas.add(cartas.pop());
        }
        return retiradas;
    }

    /**
     * Retira y entrega las cartas del monton. La cantidad que retira
     * depende de cuántas cartas quedan en el montón y serán hasta el máximo
     * que se configuró inicialmente.
     * @return Cartas retiradas.
     */
    public Pila<CartaInglesa> retirarCartas() {
        Pila<CartaInglesa> retiradas = new Pila<>();
        int maximoARetirar = cuantasCartasSeEntregan;

        while (!cartas.isEmpty() && maximoARetirar !=0) {
            CartaInglesa retirada = cartas.pop();
            retirada.makeFaceUp();
            retiradas.push(retirada);
            maximoARetirar--;
        }
        return retiradas;
    }

    /**
     * Indica si aún quedan cartas para entregar.
     * @return true si hay cartas, false si no.
     */
    public boolean hayCartas() {
        return !cartas.isEmpty();
    }

    public CartaInglesa verCarta() {
        CartaInglesa regresar = null;
        if (!cartas.isEmpty()) {
            regresar = cartas.peek();
        }
        return regresar;
    }
    /**
     * Agrega las cartas recibidas al monton y las voltea
     * para que no se vean las caras.
     * @param cartasAgregar cartas que se agregan
     */
    public void recargar(Pila<CartaInglesa> cartasAgregar) {
        while (!cartasAgregar.isEmpty()) {
            cartasAgregar.peek().makeFaceDown();
            cartas.push(cartasAgregar.pop());
        }
    }

    public CartaInglesa  getCarta(){
        return cartas.pop();
    }
}
