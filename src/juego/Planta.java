package juego;

import java.awt.Image;

import entorno.Entorno;
import entorno.Herramientas;

public class Planta {
	double x,y,escala,ancho,alto;
	Image imagen,imagenSeleccionada;
	Entorno e;
	boolean seleccionada;
	boolean plantada;
	int ticksParaDisparo; // Cuántos frames esperar entre disparos
	int ticksActuales;
	public Planta(double x, double y, Entorno e) {
		this.x = x;
		this.y = y;
		this.e = e;
		this.escala = 0.08;
		this.imagen = Herramientas.cargarImagen("planta.png");
		this.imagenSeleccionada = Herramientas.cargarImagen("plantaSeleccionada.png");
		this.seleccionada = false;
		this.plantada = false;
		this.ticksParaDisparo = 60; 
		this.ticksActuales = 0;		
	}
	
	public void dibujar() {
		if(seleccionada) {
			e.dibujarImagen(imagenSeleccionada, x, y, 0, 0.092);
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
	
	public Proyectil tickDisparo() {
		if (this.plantada) {
			this.ticksActuales++; // Incrementa el contador en cada frame
			
			if (this.ticksActuales >= this.ticksParaDisparo) {
				this.ticksActuales = 0;
				return new Proyectil(this.x, this.y);
			}
		}
		return null; // No es hora de disparar
	}
}
