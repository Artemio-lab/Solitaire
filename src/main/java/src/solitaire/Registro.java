package src.solitaire;
import src.DeckOfCards.CartaInglesa;

import java.util.ArrayList;

public class Registro {
    public enum Tipo {
        DRAW, RECARGA, WASTE_TO_TABLEAU, WASTE_TO_FOUNDATION, TABLEAU_TO_TABLEAU, TABLEAU_TO_FOUNDATION
    }

    private Tipo tipo;
    private int origen = -1;
    private int destino = -1;
    private boolean voltearUltima = false;
    private ArrayList<CartaInglesa> cartasBloque;


    public static Registro recargar(ArrayList<CartaInglesa> cartas) {
        Registro estado = new Registro();
        estado.tipo = Tipo.RECARGA;
        estado.cartasBloque = new ArrayList<>(cartas);
        return estado;
    }

    public static Registro wasteToTableau(int dest) {
        Registro estado = new Registro();
        estado.tipo = Tipo.WASTE_TO_TABLEAU;
        estado.destino = dest;
        return estado;
    }

    public static Registro wasteToFoundation(int foundationIdx) {
        Registro estado = new Registro();
        estado.tipo = Tipo.WASTE_TO_FOUNDATION;
        estado.destino = foundationIdx;
        return estado;
    }

    public static Registro tableauToTableau(int origen, int destino, ArrayList<CartaInglesa> bloque, boolean voltearUltima) {
        Registro estado = new Registro();
        estado.tipo = Tipo.TABLEAU_TO_TABLEAU;
        estado.origen = origen;
        estado.destino = destino;
        estado.cartasBloque = new ArrayList<>(bloque);
        estado.voltearUltima = voltearUltima;
        return estado;
    }

    public static Registro tableauToFoundation(int origen, int foundationIdx, boolean voltearUltima) {
        Registro estado = new Registro();
        estado.tipo = Tipo.TABLEAU_TO_FOUNDATION;
        estado.origen = origen;
        estado.destino = foundationIdx;
        estado.voltearUltima = voltearUltima;
        return estado;
    }

    public static Registro draw() {
        Registro estado = new Registro();
        estado.tipo = Tipo.DRAW;
        return estado;
    }

    public Tipo getTipo() { return tipo; }
    public int getOrigen() { return origen; }
    public int getDestino() { return destino; }
    public boolean isVoltearUltima() { return voltearUltima; }
    public ArrayList<CartaInglesa> getCartasBloque() { return cartasBloque; }

}