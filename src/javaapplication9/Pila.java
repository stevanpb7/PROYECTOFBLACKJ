package javaapplication9;

/*
 Complejidad: O(1) → operaciones rápidas.
*/


public class Pila {
    private NodoEntero inicio;  // tope de la pila

    public Pila() { inicio = null; }

    public boolean esVacia() { return inicio == null; }

    // meter un valor
    public void apilar(int v) {
        NodoEntero n = new NodoEntero(v);
        n.siguiente = inicio;  // el nuevo apunta al viejo tope
        inicio = n;            // ahora el nuevo es el tope
    }

    // sacar el último valor agregado
    public int desapilar() {
        if (esVacia()) return Integer.MAX_VALUE;
        int val = inicio.valor;
        inicio = inicio.siguiente; // avanzamos
        return val;
    }
}
