package juego;

import java.awt.Color;

import entorno.Entorno;

public class BarraSup {
	private Entorno e;

    public BarraSup(Entorno e) {
        this.e = e;
    }

    /**
     * Dibuja la barra de estado del juego con el tiempo y el contador de zombies.
     * @param tiempoJuego El contador de ticks total del juego.
     * @param enemigosEliminados El número de zombies derrotados.
     */
    public void dibujar(int tiempoJuego, int enemigosEliminados) {

        int segundos = tiempoJuego / 60; // Convertir ticks a segundos
        
        // Configurar fuente
        this.e.cambiarFont("Arial", 20, Color.WHITE);

        // Posiciones en la parte superior derecha
        // Zombies eliminados (posición X=600)
        this.e.escribirTexto("Zombies eliminados: " + enemigosEliminados, 550, 40);
        
        // Tiempo transcurrido (posición X=720, más a la derecha)
        this.e.escribirTexto("Tiempo: " + segundos + "s", 550, 70);
    }
}

