package javaapplication9;

/*
 Complejidad: O(1) → esta clase solo guarda datos simples.
*/


// Aquí simplemente guardamos su valor (A,2,3...), su palo y su valor numérico
class Carta {
    private String valor;
    private String palo;
    private int valorNumerico;

    public Carta(String valor, String palo, int valorNumerico) {
        // guardamos los datos de la carta
        this.valor = valor;
        this.palo = palo;
        this.valorNumerico = valorNumerico;
    }

    public String getValor() { return valor; }
    public String getPalo() { return palo; }
    public int getValorNumerico() { return valorNumerico; }

    @Override
    public String toString() {
        
        return valor + " de " + palo;
    }
}
