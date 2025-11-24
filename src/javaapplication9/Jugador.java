package javaapplication9;

/*
 Complejidad: O(1) → solo almacena datos y retorna valores.
*/


public class Jugador {
    private String nombre;
    private Mano mano;
    private int partidasGanadas;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.mano = new Mano();
        this.partidasGanadas = 0;
    }

    public String getNombre() { return nombre; }
    public Mano getMano() { return mano; }
    public int getPartidasGanadas() { return partidasGanadas; }
    public int getPuntaje() { return mano.calcularPuntaje(); }

    public void incrementarPartidasGanadas() {
        partidasGanadas++;  // suma una victoria
    }
}
