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
		this.x = x;
		this.y = y;
		this.velocidad = 6;
		this.e = e;
		this.vida = vida;
		this.imagen = Herramientas.cargarImagen("zombie.png");
	}
	
	public void dibujar() {
		e.dibujarImagen(imagen, x, y, 0, 0.15);
	}
	
	public void mover() {
		this.x -= this.velocidad;
	}

}
