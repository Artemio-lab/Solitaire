package src.solitaire;

import src.DeckOfCards.CartaInglesa;
import src.Main.Pila;

import java.util.Iterator;

/**
 * Modela un montículo donde se ponen las cartas
 * de por valor, alternando el color.
 *
 * @author Cecilia M. Curlango
 * @version 2025
 */
public class TableauDeck {
    Pila<CartaInglesa> cartas = new Pila<>();

    /**
     * Carga las cartas iniciales y voltea la última.
     *
     * @param cartas iniciales
     */
    public void inicializar(Pila<CartaInglesa> cartas) {
        this.cartas = cartas;
        // voltear la última carta recibida
        CartaInglesa ultima = cartas.peek();
        ultima.makeFaceUp();
    }

    /**
     * Remove cards starting from the one with a specified value.
     *
     * @param value of starting card to remove
     * @return removed cards or empty Pila if it is not possible to remove.
     */
    public Pila<CartaInglesa> removeStartingAt(int value) {
        Pila<CartaInglesa> removed = new Pila<>();
        while (!cartas.isEmpty()) {
            CartaInglesa next = cartas.peek();
            if (next.isFaceup()) {
                if (next.getValor() <= value) {
                    removed.push(cartas.pop());
                }
            }
        }
        return removed;
    }

    public CartaInglesa viewCardStartingAt(int value) {
        CartaInglesa cartaConElValorDeseado = null;
        while (!cartas.isEmpty()) {
            if (cartas.peek().isFaceup()) {
                if (cartas.peek().getValor() <= value) {
                    cartaConElValorDeseado = cartas.pop();
                    break;
                }
            }
        }
        return cartaConElValorDeseado;
    }

    /**
     * Agrega una carta volteada al montículo. Sólo la agrega si:
     * A) es la siguiente carta en la secuencia
     * B) está vacio y la carta es un Rey
     *
     * @param carta que se intenta almancenar
     * @return true si se pudo guardar la carta, false si no
     */
    public boolean agregarCarta(CartaInglesa carta) {
        boolean agregado = false;

        if (sePuedeAgregarCarta(carta)) {
            carta.makeFaceUp();
            cartas.push(carta);
            agregado = true;
        }
        return agregado;
    }

    /**
     * Obtener la última carta del montículo sin removerla
     *
     * @return la carta que está al final, null si estaba vacio
     */
    CartaInglesa verUltimaCarta() {
        CartaInglesa ultimaCarta = null;
        if (!cartas.isEmpty()) {
            ultimaCarta = cartas.peek();
        }
        return ultimaCarta;
    }

    /**
     * Remover la última carta del montículo.
     *
     * @return la carta que removió, null si estaba vacio
     */
    CartaInglesa removerUltimaCarta() {
        CartaInglesa ultimaCarta = null;
        if (!cartas.isEmpty()) {
            ultimaCarta = cartas.pop();
            if (!cartas.isEmpty()) {
                // voltea la siguiente carta del tableau
                cartas.peek().makeFaceUp();
            }
        }
        return ultimaCarta;
    }


    /**
     * Agrega un bloque de cartas al Tableau si la primera carta de las cartas recibidas
     * es de color alterno a la última carta del tableau y también es la siguiente.
     *
     * @param cartasRecibidas
     * @return true si se pudo agregar el bloque, false si no
     */
    public boolean agregarBloqueDeCartas(Pila<CartaInglesa> cartasRecibidas) {
        boolean resultado = false;

        if (!cartasRecibidas.isEmpty()) {
            // si la primera carta del bloque recibido se puede agregar al tableau actual
            if (sePuedeAgregarCarta(cartasRecibidas.peek())) {
                // se agrega todo el bloque
                while (!cartasRecibidas.isEmpty()){
                    cartas.push(cartasRecibidas.pop());
                }
                resultado = true;
            }
        }
        return resultado;
    }

    /**
     * Indica si está vacío  el Tableau
     *
     * @return true si no tiene cartas restantes, false si tiene cartas.
     */
    public boolean isEmpty() {
        return cartas.isEmpty();
    }

    /**
     * Verifica si la carta que recibe puede ser la siguiente del tableau actual.
     *
     * @param cartaInicialDePrueba
     * @return true si puede ser la siguiente, false si no
     */
    public boolean sePuedeAgregarCarta(CartaInglesa cartaInicialDePrueba) {
        boolean resultado = false;
        if (!cartas.isEmpty()) {
            CartaInglesa ultima = cartas.peek();
            if (!ultima.getColor().equals(cartaInicialDePrueba.getColor())) {
                if (ultima.getValor() == cartaInicialDePrueba.getValor() + 1) {
                    resultado = true;
                }
            }
        } else {
            // Está vacio el tableau, solo se puede agregar la cara si es rey
            if (cartaInicialDePrueba.getValor() == 13) {
                resultado = true;
            }
        }
        return resultado;
    }

    /**
     * Obtiene la última carta del Tableau sin removerla.
     * @return última carta, null si no hay cartas
     */
    public CartaInglesa getUltimaCarta() {
        CartaInglesa ultimaCarta = null;
        if (!cartas.isEmpty()) {
            ultimaCarta = cartas.peek();
        }
        return ultimaCarta;
    }

    public Pila<CartaInglesa> getCards() {
        return cartas;
    }
}