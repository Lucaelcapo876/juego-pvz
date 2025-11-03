package juego;
import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class Proyectil {
    double x, y, velocidad;
    Image imagen;

    public Proyectil(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocidad = 10;
        this.imagen = Herramientas.cargarImagen("bola.png");
    }

    public void dibujar(Entorno e) {
    	e.dibujarImagen(imagen, x, y, 0, 0.1);
    }

    public void mover() {
        this.x += this.velocidad;
    }

    public double getX() { 
    	return x; 
    }
    
    public double getY() { 
    	return y; 
    }
}