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
        this.velocidad = 10; // Ajusta la velocidad como quieras
        // this.imagen = Herramientas.cargarImagen("bolaDeFuego.png"); // Necesitarás una imagen
    }

    public void dibujar(Entorno e) {
        // e.dibujarImagen(imagen, x, y, 0, 0.1);
        e.dibujarCirculo(x, y, 10, java.awt.Color.ORANGE); // Temporal, mientras no tienes imagen
    }

    public void mover() {
        this.x += this.velocidad; // Se mueve a la derecha 
    }

    // Getters para colisiones
    public double getX() { return x; }
    public double getY() { return y; }
}