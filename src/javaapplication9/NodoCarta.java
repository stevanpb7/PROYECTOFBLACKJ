package javaapplication9;

/*
 Complejidad: O(1) → cada nodo solo guarda una carta y un puntero.
*/


public class NodoCarta {
    Carta carta;            // la carta que guarda el nodo
    NodoCarta siguiente;    // apunta al siguiente nodo

    public NodoCarta(Carta c) {
        this.carta = c;
        this.siguiente = null;  
    }
}
