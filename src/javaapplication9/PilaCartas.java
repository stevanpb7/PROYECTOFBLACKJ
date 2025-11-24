package javaapplication9;

/*
 Complejidad: O(1) → apilar y desapilar son inmediatos.
*/


public class PilaCartas {
    private NodoCarta tope;   // apunta a la carta más reciente

    public PilaCartas() {
        this.tope = null;
    }

    public boolean esVacia() {
        return tope == null;
    }

    // guardamos una carta encima del historial
    public void apilarCarta(Carta c) {
        NodoCarta n = new NodoCarta(c);
        n.siguiente = tope;  
        tope = n;            // ahora este es el tope
    }

    // sacamos la última carta registrada
    public Carta desapilarCarta() {
        if (esVacia()) return null;
        Carta c = tope.carta;    
        tope = tope.siguiente;   // movemos el tope hacia abajo
        return c;
    }
}
