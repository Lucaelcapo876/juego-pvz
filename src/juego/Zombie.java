package juego;

import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;

public class Zombie {
	double x,y;
	int vida;
	Image imagen;
	Entorno e;
	public Zombie(double x, double y, int vida, Entorno e) {
		this.x = x;
		this.y = y;
		this.e = e;
		this.vida = vida;
		this.imagen = Herramientas.cargarImagen("zombie.png");
	}

}
