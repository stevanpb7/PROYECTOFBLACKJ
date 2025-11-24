package javaapplication9;

import java.util.Random;

/*
 Complejidad: O(n) → recorrer y mezclar las 52 cartas.
*/


public class Baraja {

    private NodoCarta primera;  
    private int tamaño;

    private static final String[] PALOS = {"Corazones", "Diamantes", "Picas", "Tréboles"};
    private static final String[] VALORES = {"A","2","3","4","5","6","7","8","9","10","J","Q","K"};
    private static final int[] VAL_NUM = {11,2,3,4,5,6,7,8,9,10,10,10,10};

    public Baraja() {
        primera = null;
        tamaño = 0;
    }

    // crea las 52 cartas en orden
    public void inicializar() {
        primera = null;
        tamaño = 0;

        for (int p = 0; p < PALOS.length; p++) {
            for (int v = 0; v < VALORES.length; v++) {
                agregarAlFinal(new Carta(VALORES[v], PALOS[p], VAL_NUM[v]));
            }
        }
    }

    // agrega nueva carta al final de la lista enlazada
    private void agregarAlFinal(Carta carta) {
        NodoCarta n = new NodoCarta(carta);

        if (primera == null) {
            primera = n;
        } else {
            NodoCarta actual = primera;
            while (actual.siguiente != null)
                actual = actual.siguiente;

            actual.siguiente = n;
        }

        tamaño++;
    }

    // mezcla todas las cartas usando Fisher–Yates 
    public void barajar() {
        if (tamaño <= 1) return;

        // copiamos la lista en un arreglo
        Carta[] arr = new Carta[tamaño];
        NodoCarta cur = primera;
        int i = 0;

        while (cur != null) {
            arr[i++] = cur.carta;
            cur = cur.siguiente;
        }

        // mezclamos
        Random r = new Random();
        for (int j = arr.length - 1; j > 0; j--) {
            int k = r.nextInt(j + 1);
            Carta aux = arr[j];
            arr[j] = arr[k];
            arr[k] = aux;
        }

        // reconstruimos la lista con las cartas en nuevo orden
        primera = null;
        tamaño = 0;

        for (Carta c : arr) agregarAlFinal(c);
    }

    // reparte la primera carta 
    public Carta repartirCarta() {
        if (primera == null) return null;

        Carta c = primera.carta;
        primera = primera.siguiente;
        tamaño--;

        return c;
    }

    public boolean estaVacia() {
        return primera == null;
    }
}
