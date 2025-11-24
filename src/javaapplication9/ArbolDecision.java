package javaapplication9;

/*
 Complejidad: O(1) porque el árbol es fijo y muy pequeño.
*/

// Nodo del árbol de decisión del dealer
class NodoDecision {
    int valor;
    boolean accion; // true = pedir carta, false = plantarse
    NodoDecision izq, der;

    public NodoDecision(int valor, boolean accion) {
        this.valor = valor;
        this.accion = accion;
        this.izq = null;
        this.der = null;
    }
}

// Árbol binario que usa el dealer para decidir si pedir o no
public class ArbolDecision {

    private NodoDecision raiz;

    public ArbolDecision() {
        // Nodo 
        raiz = new NodoDecision(17, false);

        // pedir (<17) o plantarse (>=17)
        raiz.izq = new NodoDecision(0, true);   // pedir
        raiz.der = new NodoDecision(0, false);  // plantarse
    }

    // decide según el puntaje actual
    public boolean debePedirCarta(int puntaje) {
        if (puntaje < raiz.valor) return raiz.izq.accion;
        return raiz.der.accion;
    }
}
