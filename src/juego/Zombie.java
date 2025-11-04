package juego;

import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;

public class Zombie {
	double x, y, velocidad;
	int vida;
	Image imagen;
	Entorno e;

	public Zombie(double x, double y, int vida, Entorno e) {
		this.x = x;														// Posición inicial x del zombie
		this.y = y;														// Posición inicial y del zombie
		this.velocidad = (Math.random() * 1.5) + 0.01;					// Velocidad aleatoria entre 1.0 y 2.5
		this.e = e;														// Entorno del juego
		this.vida = vida;												// Vida inicial del zombie
		this.imagen = Herramientas.cargarImagen("zombie.png");				// Carga la imagen del zombie
	}
	
	// Dibuja el zombie en el entorno
	public void dibujar() {
		e.dibujarImagen(imagen, x, y, 0, 0.1);
	}
	
	// Mueve el zombie hacia la izquierda
	public void mover() {
		if (this.velocidad == 0) {			// Si el zombie está detenido
			this.velocidad = (Math.random() * 1.5) + 0.01;	// Vuelve a asignar una velocidad aleatoria
		}
		else{
			this.x -= this.velocidad;
		}
	}

	// Detiene el movimiento del zombie
	public void detener() {
		this.velocidad = 0;
	}

}
