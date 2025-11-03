package juego;

import java.awt.Color;

import entorno.Entorno;

public class BarraSup {
	private Entorno e;

    public BarraSup(Entorno e) {    // Constructor de la barra superior
        this.e = e;
    }
    public void dibujar(int tiempoJuego, int enemigosEliminados, int enemigosRestantes) { // AÑADIR TERCER PARÁMETRO

        int segundos = tiempoJuego / 100; // Convertir ticks a segundos
        
        // Configurar fuente
        this.e.cambiarFont("Niagara Engraved", 40, Color.WHITE);

        this.e.escribirTexto("Restantes: " + enemigosRestantes, 580, 30);
        
        // Zombies eliminados (Ajustar posición Y)
        this.e.escribirTexto("Zombies eliminados: " + enemigosEliminados, 580, 60);
        
        // Tiempo transcurrido (Ajustar posición Y)
        this.e.escribirTexto("Tiempo: " + segundos + "s", 580, 90);
    }
}

