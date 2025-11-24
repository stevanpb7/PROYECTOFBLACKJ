package javaapplication9;

/*
 Complejidad: O(1) promedio → acceso rápido por hash.
*/


public class TablaHash {

    private String[] tabla;

    public TablaHash(int tamaño) {
        tabla = new String[tamaño];
    }

    // generamos una posición usando hashCode
    private int hash(String clave) {
        return Math.abs(clave.hashCode() % tabla.length);
    }

    // guarda un valor usando la clave como índice
    public void guardar(String clave, String valor) {
        int pos = hash(clave);
        tabla[pos] = valor;
    }

    // recupera un valor por su clave
    public String obtener(String clave) {
        int pos = hash(clave);
        return tabla[pos];
    }
}
