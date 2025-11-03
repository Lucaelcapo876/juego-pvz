package juego;

import java.awt.Color;

import entorno.Entorno;

public class BarraSup {
	private Entorno e;

    public BarraSup(Entorno e) {    // Constructor de la barra superior
        this.e = e;
    }

    /**
     * Dibuja la barra de estado del juego con el tiempo y el contador de zombies.
     * tiempoJuego El contador de ticks total del juego.
     * enemigosEliminados El n�mero de zombies derrotados.
     */
    public void dibujar(int tiempoJuego, int enemigosEliminados) {

        int segundos = tiempoJuego / 100; // Convertir ticks a segundos
        
        // Configurar fuente
        this.e.cambiarFont("Niagara Engraved", 40, Color.WHITE);

        // Posiciones en la parte superior derecha
        // Zombies eliminados (posici�n X=550)
        this.e.escribirTexto("Zombies eliminados: " + enemigosEliminados, 550, 40);
        
        // Tiempo transcurrido (posici�n X=550, m�s a la derecha)
        this.e.escribirTexto("Tiempo: " + segundos + "s", 550, 70);
    }
}

