package juego;
import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class Explosion {
    double x, y, escala;
    Image imagen;
    Entorno e;
    int ticksRestantes; // Contador de ticks restantes

    public Explosion(double x, double y, Entorno e) {
        this.x = x;
        this.y = y;
        this.e = e;
        this.escala = 0.3;
        this.imagen = Herramientas.cargarImagen("explosion.png");
        this.ticksRestantes = 60; // Duración de la explosión en ticks
    }

    public void dibujar(Entorno e) {
        if (ticksRestantes > 0) {
            e.dibujarImagen(imagen, x, y, 0, escala);
            ticksRestantes--;
        }
    }

    boolean termino() {
        return ticksRestantes <= 0;
    }   
}