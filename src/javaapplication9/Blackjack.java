package javaapplication9;

import java.util.Scanner;

/*
 Complejidad general: O(n) → porque en cada ronda se recorren las cartas del jugador y dealer.
*/


public class Blackjack {

    private Baraja baraja;            // la baraja hecha con lista enlazada
    private Jugador jugador;          
    private Jugador dealer;          
    private ArbolDecision logicaDealer; // árbol binario para decidir si pide carta
    private Scanner scanner;          
    private PilaCartas historial;     
    private Cola turnos;              // cola para manejar los turnos
    private TablaHash tablaEstado;    

    public Blackjack() {
        baraja = new Baraja();
        logicaDealer = new ArbolDecision();
        scanner = new Scanner(System.in);
        historial = new PilaCartas();
        turnos = new Cola();
        tablaEstado = new TablaHash(20); 
    }

    
    public void iniciar() {

        System.out.println("Bienvenido al Blackjack ");
        System.out.print("Ingresa tu nombre: ");

        String nombre = scanner.nextLine().trim();
        if (nombre.isEmpty()) nombre = "Jugador";

        jugador = new Jugador(nombre);
        dealer = new Jugador("Dealer");

        tablaEstado.guardar("jugador_nombre", jugador.getNombre()); // almacenar en hash

        boolean seguir = true;

        while (seguir) {
            jugarRonda(); 

            System.out.print("\n¿Jugar otra ronda? (s/n): ");
            String r = scanner.nextLine().trim();

            if (!r.equalsIgnoreCase("s"))
                seguir = false;
        }

        System.out.println("Gracias por jugar.");
        System.out.println("Partidas ganadas por " + jugador.getNombre() + ": " + jugador.getPartidasGanadas());
    }

    
    private void jugarRonda() {

        // preparamos la baraja
        baraja.inicializar();
        baraja.barajar();

        historial = new PilaCartas(); // reseteamos historial
        turnos = new Cola();          // reseteamos cola de turnos

        jugador.getMano().limpiar();
        dealer.getMano().limpiar();

        System.out.println("\n=== Nueva Ronda ===");

        // turnos: jugador = 1, dealer = 2
        turnos.encolar(1);
        turnos.encolar(2);

        // Repartimos las dos cartas iniciales
        repartirCartaInicial(jugador);
        repartirCartaInicial(dealer);

        // Mostramos solo una carta del dealer
        mostrarManoParcialJugador();

        // Turno del jugador
        turnoJugador();

        // Turno del dealer 
        if (jugador.getPuntaje() <= 21) {
            turnoDealer();
        }

        // Al final mostramos todo y sacamos ganador
        mostrarResultados();
    }

    private void repartirCartaInicial(Jugador j) {
        Carta c1 = baraja.repartirCarta();
        Carta c2 = baraja.repartirCarta();

        j.getMano().agregarCarta(c1);
        j.getMano().agregarCarta(c2);

        historial.apilarCarta(c1);
        historial.apilarCarta(c2);
    }

    private void turnoJugador() {
        System.out.println("\n--- Turno de " + jugador.getNombre() + " ---");

        while (true) {
            int puntaje = jugador.getPuntaje();

            if (puntaje == 21) {
                System.out.println("¡BLACKJACK!");
                break;
            } else if (puntaje > 21) {
                System.out.println("Te pasaste de 21.");
                break;
            }

            System.out.print("¿Deseas carta? (s/n): ");
            String r = scanner.nextLine().trim();

            if (r.equalsIgnoreCase("s")) {
                Carta nueva = baraja.repartirCarta();
                System.out.println("Tomaste: " + nueva);

                jugador.getMano().agregarCarta(nueva);
                historial.apilarCarta(nueva);

                System.out.println("Puntaje actual: " + jugador.getPuntaje());
            } else {
                break;
            }
        }
    }

    private void turnoDealer() {
        System.out.println("\n--- Turno del Dealer ---");
        mostrarManoCompleta(dealer);

        while (logicaDealer.debePedirCarta(dealer.getPuntaje())) {

            Carta nueva = baraja.repartirCarta();
            System.out.println("Dealer toma: " + nueva);

            dealer.getMano().agregarCarta(nueva);
            historial.apilarCarta(nueva);

            if (dealer.getPuntaje() > 21) {
                System.out.println("Dealer se pasó de 21.");
                break;
            }
        }

        System.out.println("Dealer se planta con: " + dealer.getPuntaje());
    }

    private void mostrarResultados() {
        System.out.println("\n=== RESULTADOS ===");

        mostrarManoCompleta(jugador);
        mostrarManoCompleta(dealer);

        int pj = jugador.getPuntaje();
        int pd = dealer.getPuntaje();

        String ganador;

        if (pj > 21) {
            ganador = "Dealer (jugador se paso)";
        } else if (pd > 21) {
            ganador = jugador.getNombre();
            jugador.incrementarPartidasGanadas();
        } else if (pj > pd) {
            ganador = jugador.getNombre();
            jugador.incrementarPartidasGanadas();
        } else if (pd > pj) {
            ganador = "Dealer";
        } else {
            ganador = "Empate";
        }

        System.out.println("\nGANADOR: " + ganador);

        tablaEstado.guardar("ultimo_ganador", ganador);
    }

    // Muestra mano del jugador + una carta del dealer
    private void mostrarManoParcialJugador() {

        System.out.println("\nTu mano:");
        for (Carta c : jugador.getMano().getCartas())
            System.out.println("  " + c);

        System.out.println("Puntaje: " + jugador.getPuntaje());

        System.out.println("\nDealer muestra:");
        Carta[] cartasDealer = dealer.getMano().getCartas();
        if (cartasDealer.length > 0) {
            System.out.println("  " + cartasDealer[0]);
            System.out.println("  [carta oculta]");
        }
    }

    // Muestra todas las cartas de un jugador
    private void mostrarManoCompleta(Jugador j) {
        System.out.println("\n" + j.getNombre() + " tiene:");
        for (Carta c : j.getMano().getCartas())
            System.out.println("  " + c);

        System.out.println("Puntaje: " + j.getPuntaje());
    }
}
