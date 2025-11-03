package juego;

import java.awt.Color;
import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class BarraSup {
	private Entorno e;
	Image imagen;

    public BarraSup(Entorno e) {    // Constructor de la barra superior
        this.e = e;
        this.imagen = Herramientas.cargarImagen("marco.png");
    }
    
    public void dibujar(int tiempoJuego, int enemigosEliminados, int enemigosRestantes) { 

    /**
     * Dibuja la barra de estado del juego con el tiempo y el contador de zombies.
     * tiempoJuego El contador de ticks total del juego.
     * enemigosEliminados El nï¿½mero de zombies derrotados.
     */
    	
        int segundos = tiempoJuego / 100; // Convertir ticks a segundos
        this.e.dibujarImagen(imagen, 400, -333, 0, 1.35);
        // Configurar fuente
        this.e.cambiarFont("Niagara Engraved", 35, Color.WHITE);

        this.e.escribirTexto("Restantes: " + enemigosRestantes, 580, 30);
        
        // Zombies eliminados (Ajustar posicion Y)
        this.e.escribirTexto("Zombies eliminados: " + enemigosEliminados, 580, 60);
        
        // Tiempo transcurrido (Ajustar posicion Y)
        this.e.escribirTexto("Tiempo: " + segundos + "s", 580, 90);

    }
}

