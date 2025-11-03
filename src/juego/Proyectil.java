package juego;
import java.awt.Image;
import entorno.Entorno;

public class Proyectil {
    double x, y, velocidad;
    Image imagen;

    public Proyectil(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocidad = 10;
    }

    public void dibujar(Entorno e) {
        e.dibujarCirculo(x, y, 10, java.awt.Color.ORANGE);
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