package juego;

import java.awt.Color;

import entorno.Entorno;

public class BarraSup {
	private Entorno e;

    public BarraSup(Entorno e) {    // Constructor de la barra superior
        this.e = e;
    }
<<<<<<< HEAD
    public void dibujar(int tiempoJuego, int enemigosEliminados, int enemigosRestantes) { // AÑADIR TERCER PARÁMETRO
=======

    /**
     * Dibuja la barra de estado del juego con el tiempo y el contador de zombies.
     * tiempoJuego El contador de ticks total del juego.
     * enemigosEliminados El n�mero de zombies derrotados.
     */
    public void dibujar(int tiempoJuego, int enemigosEliminados) {
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13

        int segundos = tiempoJuego / 100; // Convertir ticks a segundos
        
        // Configurar fuente
        this.e.cambiarFont("Niagara Engraved", 40, Color.WHITE);

<<<<<<< HEAD
        this.e.escribirTexto("Restantes: " + enemigosRestantes, 580, 30);
        
        // Zombies eliminados (Ajustar posición Y)
        this.e.escribirTexto("Zombies eliminados: " + enemigosEliminados, 580, 60);
        
        // Tiempo transcurrido (Ajustar posición Y)
        this.e.escribirTexto("Tiempo: " + segundos + "s", 580, 90);
=======
        // Posiciones en la parte superior derecha
        // Zombies eliminados (posici�n X=550)
        this.e.escribirTexto("Zombies eliminados: " + enemigosEliminados, 550, 40);
        
        // Tiempo transcurrido (posici�n X=550, m�s a la derecha)
        this.e.escribirTexto("Tiempo: " + segundos + "s", 550, 70);
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
    }
}

