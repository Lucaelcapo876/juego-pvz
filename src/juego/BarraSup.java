package juego;

import java.awt.Color;
import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class BarraSup {
	private Entorno e;

    // Fondos e imágenes
	Image imagen; 
    Image cartaNuez, cartaNuezBloqueada;
    Image cartaPlanta, cartaPlantaBloqueada;

    int xPlanta = 50;
    int yPlanta = 50;
    int xNuez = 150;
    int yNuez = 50;


    public BarraSup(Entorno e) {    // Constructor de la barra superior
        this.e = e;
        this.imagen = Herramientas.cargarImagen("marcoLargo.png");
        this.cartaPlanta = Herramientas.cargarImagen("cartaPlantaRoja.png");
        this.cartaPlantaBloqueada = Herramientas.cargarImagen("cartaPlantaBloqueada.png");
        this.cartaNuez = Herramientas.cargarImagen("cartaNuezRoja.png");
        this.cartaNuezBloqueada = Herramientas.cargarImagen("cartaNuezBloqueada.png");
    }
    
    public void dibujar(int tiempoJuego, int enemigosEliminados, int enemigosRestantes, double progresoPlanta, double progresoNuez, boolean disponiblePlanta, boolean disponibleNuez) { 

    /**
     * Dibuja la barra de estado del juego con el tiempo y el contador de zombies.
     * tiempoJuego El contador de ticks total del juego.
     * enemigosEliminados El nï¿½mero de zombies derrotados.
     */

        int segundos = tiempoJuego / 100; // Convertir ticks a segundos

        this.e.dibujarImagen(imagen, 400, -189, 0, 0.90); // Dibujar el fondo de la barra superior
        //this.e.dibujarImagen(imagen, 400, -333, 0, 1.35); // Dibujar el fondo de la barra superior
        

        //textos // Configurar fuente
        this.e.cambiarFont("Niagara Engraved", 35, Color.WHITE);    // Cambiar fuente y tamaño
        this.e.escribirTexto("Restantes: " + enemigosRestantes, 605, 30);   // Zombies restantes
        this.e.escribirTexto("Zombies eliminados: " + enemigosEliminados, 605, 60);    // Zombies eliminados (Ajustar posicion Y)
        this.e.escribirTexto("Tiempo: " + segundos + "s", 605, 90); //Tiempo transcurrido
        //

        //cartas planta
        Image esCartaPlanta;
        if (disponiblePlanta) {
            esCartaPlanta = cartaPlanta;
        }
        else{
            esCartaPlanta = cartaPlantaBloqueada;
        }
        if (esCartaPlanta != null) {          // si la imagen de la carta de planta se cargó correctamente
        	this.e.dibujarImagen(esCartaPlanta, xPlanta, yPlanta, 0, 0.095);    // dibuja la carta de planta en las coordenadas especificadas
        }

        //cartas nuez
        Image esCartaNuez;
        if (disponibleNuez) {
            esCartaNuez = cartaNuez;
        }
        else{
            esCartaNuez = cartaNuezBloqueada;
        }
        if (esCartaNuez != null) {
        	this.e.dibujarImagen(esCartaNuez, xNuez, yNuez, 0, 0.095);
        }

        //carta zombie
        this.e.dibujarImagen(Herramientas.cargarImagen("cartaZombie2.png"), 550, 50, 0, 0.095);     // Carta de zombie
        
        //barras de carga
        dibujarBarra(xPlanta, yPlanta + 40, 80, 4, progresoPlanta); // Barra de carga para planta
        dibujarBarra(xNuez, yNuez + 40, 80, 4, progresoNuez);       // Barra de carga para nuez

    }


    private void dibujarBarra(int x, int y, int ancho, int alto, double progreso) {
        progreso = Math.max(0, Math.min(1, progreso)); // Asegurar que el progreso esté entre 0 y 1
        e.dibujarRectangulo(x, y, ancho, alto, 0, Color.RED);

        // Dibujar la barra de progreso (verde)
        int anchoProgreso = (int)(ancho * progreso);

        //rectangulos en entorno centrados, asi que ajusto el centro del relleno
        int xProgreso = x - (ancho - anchoProgreso) / 2;
        e.dibujarRectangulo(xProgreso, y, anchoProgreso, alto, 0, Color.GREEN);
    }
}

