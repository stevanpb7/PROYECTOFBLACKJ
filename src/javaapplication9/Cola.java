package javaapplication9;

/*
 Complejidad: O(1) → encolar y desencolar son inmediatos.
*/

// Cola simple FIFO 
public class Cola {
    private NodoEntero frente;  // quien está primero
    private NodoEntero fin;     // quien está último

    public Cola() { frente = null; fin = null; }

    public boolean esVacia() { return frente == null; }

    // entra al final
    public void encolar(int v) {
        NodoEntero n = new NodoEntero(v);
        if (frente == null) {
            frente = fin = n;          // cola vacía
        } else {
            fin.siguiente = n;         // se agrega al final
            fin = n;
        }
    }

    // sale el primero
    public int desencolar() {
        if (esVacia()) return Integer.MAX_VALUE;
        int v = frente.valor;
        frente = frente.siguiente;   // movemos el frente

        if (frente == null) fin = null;  // cola quedó vacía
        return v;
    }
}
