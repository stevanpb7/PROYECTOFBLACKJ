package javaapplication9;

/*
 Complejidad: O(1) → nodo simple con un número entero.
*/

// Nodo que se usa tanto para la pila como para la cola
public class NodoEntero {
    int valor;
    NodoEntero siguiente;

    public NodoEntero(int v){
        this.valor = v;           // guardamos el número
        this.siguiente = null;    // no apunta a nadie todavía
    }
}
