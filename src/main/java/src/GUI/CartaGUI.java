package src.GUI;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import src.DeckOfCards.Carta;

import java.util.Objects;

/**
 * Le da imagen a una carta.
 *
 * @author Artemio Hernandez Villalobos
 * @version 2026
 */

public class CartaGUI extends StackPane {

    private static final double CARD_WIDTH = 120;
    private static final double CARD_HEIGHT = 160;

    private Carta carta;
    private ImageView imageView;

    public CartaGUI(Carta carta) {
        this.carta = carta;
        inicializar();
    }

    public CartaGUI() {
        this.carta = null;
        inicializar();
    }

    private void inicializar() {

        imageView = new ImageView();
        imageView.setFitWidth(CARD_WIDTH);
        imageView.setFitHeight(CARD_HEIGHT);
        imageView.setPreserveRatio(true);

        actualizarImagen();

        getChildren().add(imageView);

    }

    public void setCarta(Carta carta) {
        this.carta = carta;
        actualizarImagen();
    }

    public Carta getCarta() {
        return carta;
    }

    public void actualizarImagen() {
        String url = obtenerUrl();
        Image image = cargarImagen(url);
        imageView.setImage(image);
    }

    private String obtenerUrl() {

        if (carta == null) {
            return "/cards/null.png";
        }

        if (carta.isFaceup()) {
            return "/cards/" + carta.getPalo() + "_card_" + carta.getValor() + ".png";
        } else {
            return "/cards/back_4.png";
        }
    }

    private Image cargarImagen(String url) {

        try {
            return new Image(
                    Objects.requireNonNull(getClass().getResource(url)).toExternalForm()
            );
        } catch (Exception e) {
            System.out.println("No se pudo cargar la imagen: " + url);
            return new Image(
                    Objects.requireNonNull(getClass().getResource("/cards/back_4.png")).toExternalForm()
            );
        }
    }
}
