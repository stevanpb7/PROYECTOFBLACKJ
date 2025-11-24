package javaapplication9;

/*
 Complejidad: O(n) → sumar cartas recorre la lista de cartas.
*/

// Clase que maneja las cartas de un jugador
public class Mano {

    private Carta[] cartas;
    private int cantidad;

    public Mano() {
        cartas = new Carta[12];   // nunca se pasan de 12 cartas
        cantidad = 0;
    }

    public void agregarCarta(Carta c) {
        // la carta al arreglo
        cartas[cantidad++] = c;
    }

    public Carta[] getCartas() {
        Carta[] copia = new Carta[cantidad];
        System.arraycopy(cartas, 0, copia, 0, cantidad);
        return copia;
    }

    public void limpiar() {
        cantidad = 0;  
    }

    // calcula el puntaje considerando el As como 11 o 1 según convenga
    public int calcularPuntaje() {
        int puntaje = 0;
        int ases = 0;

        // sumamos normalmente las cartas
        for (int i = 0; i < cantidad; i++) {
            puntaje += cartas[i].getValorNumerico();
            if ("A".equals(cartas[i].getValor())) ases++;
        }

        // si nos pasamos de 21, convertimos As de 11 a 1
        while (puntaje > 21 && ases > 0) {
            puntaje -= 10;
            ases--;
        }

        return puntaje;
    }
}
