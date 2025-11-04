package juego;

import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class Nuez {
	double x,y,escala;
	Image imagen, imagenSeleccionada;
	Entorno e;
	boolean seleccionada;
	boolean plantada;
	int ticksDesdeUltimoGolpe;
	int cooldownGolpe = 60;
    int resistenciaMaxima = 3; 
    int resistenciaActual; 
    
	public Nuez(double x, double y, Entorno e) {
		this.x = x;
		this.y = y;
		this.e = e;
		this.escala = 0.075; 
		this.imagen = Herramientas.cargarImagen("nuez.png");
		this.imagenSeleccionada = Herramientas.cargarImagen("nuezSeleccionada.png"); 
		this.seleccionada = false;
		this.plantada = false;
        this.resistenciaActual = resistenciaMaxima;
        this.ticksDesdeUltimoGolpe = 0;
	}

    // Método para manejar la colisión y reducir la resistencia
	public void recibirGolpe() {
	    // Solo recibe golpe si el cooldown terminó
		if (this.ticksDesdeUltimoGolpe == 0) {
	        this.resistenciaActual--;
	        this.ticksDesdeUltimoGolpe = cooldownGolpe;
	    }
	}

	public void bajaCooldown() {					// Baja el cooldown de daño
	    // Maneja el cooldown de daño
	    if (this.ticksDesdeUltimoGolpe > 0) {			// Si el cooldown está activo	
	        this.ticksDesdeUltimoGolpe--;					// Decrementa el contador de cooldown
		}
	}
    
    public boolean fueDestruida() {					// Verifica si la nuez fue destruida
        return this.resistenciaActual <= 0;			// Si la resistencia actual es menor o igual a 0, la nuez fue destruida
    }
    
    public double getResistencia() {				// Obtiene la resistencia actual de la nuez
        return this.resistenciaActual;				// Devuelve la resistencia actual
    }
	
	public void dibujar() {
		if(seleccionada) {
			e.dibujarImagen(imagenSeleccionada, x, y, 0, 0.085);
		}
		e.dibujarImagen(imagen, x, y, 0, escala);
	}
	
	public double distancia(double x1, double y1, double x2, double y2) {
		return Math.sqrt( (x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2) );
	}
	
	public boolean encima(double xM, double yM) {
		return distancia(xM,yM,this.x,this.y) < 40;
	}
	
	public void arrastrar(double xM, double yM) {
		this.x = xM;
		this.y = yM;
	}
	
}