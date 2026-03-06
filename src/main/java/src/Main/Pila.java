package src.Main;

public class Pila <T> {
    private int tope;
    private T[] pila;

    //crea una pila que puede contener 100 elementos
    public Pila() {
        pila = (T[]) new Object[100];
        tope = -1;
    }

    //crea una pula con el tope que se le mande
    public Pila(int tope) {
        pila = (T[]) new Object[tope];
        this.tope = -1;
    }

    //dagrega un dato a la pila mientras no este llena
    public void push(T dato) {
        if (!isFull()) this.pila[++tope] = dato;
    }

    //regresa un dato de la pila mientres no este vacia
    public T pop() {
        return (isEmpty() ? null : pila[tope--]);
    }

    //revisa si esta vacia
    public boolean isEmpty() {
        return (tope == -1);
    }

    //revisa si esta llena
    public boolean isFull() {
        return (tope == pila.length - 1);
    }

    public T peek(){
        return (isEmpty())?null:pila[tope];
    }
}