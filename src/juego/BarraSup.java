package juego;

import java.awt.Color;
import java.awt.Image;
import entorno.Entorno;
import entorno.Herramientas;

public class BarraSup {
    Entorno e;

    // Fondos e imágenes
	Image imagen; 
    Image cartaNuez, cartaNuezBloqueada;
    Image cartaPlanta, cartaPlantaBloqueada;
    Image cartaPapa, cartaPapaBloqueada;
    Image cartaZombie;
    int xPlanta = 50;
    int yPlanta = 50;
    int xNuez = 150;
    int yNuez = 50;
    int xPapa = 250;
    int yPapa = 50;
    int xZombie = 550;
    int yZombie = 50;


    public BarraSup(Entorno e) {    // Constructor de la barra superior
        this.e = e;
        this.imagen = Herramientas.cargarImagen("marcoLargo.png");
        this.cartaPlanta = Herramientas.cargarImagen("cartaPlantaRoja.png");
        this.cartaPlantaBloqueada = Herramientas.cargarImagen("cartaPlantaBloqueada.png");
        this.cartaNuez = Herramientas.cargarImagen("cartaNuezRoja.png");
        this.cartaNuezBloqueada = Herramientas.cargarImagen("cartaNuezBloqueada.png");
        this.cartaPapa = Herramientas.cargarImagen("cartaPapaRoja.png");
        this.cartaPapaBloqueada = Herramientas.cargarImagen("cartaPapaBloqueada.png");
        this.cartaZombie = Herramientas.cargarImagen("cartaZombie2.png");
    }

    public void dibujar(int tiempoJuego, int enemigosEliminados, int enemigosRestantes, double progresoPlanta, double progresoNuez, double progresoPapa, boolean disponiblePlanta, boolean disponibleNuez, boolean disponiblePapa) {

    /**
     * Dibuja la barra de estado del juego con el tiempo y el contador de zombies.
     * tiempoJuego El contador de ticks total del juego.
     * enemigosEliminados El número de zombies derrotados.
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

        //cartas papa
        Image esCartaPapa;
        if (disponiblePapa) {
            esCartaPapa = cartaPapa;
        }
        else{
            esCartaPapa = cartaPapaBloqueada;
        }
        if (esCartaPapa != null) {
        	this.e.dibujarImagen(esCartaPapa, xPapa, yPapa, 0, 0.095);
        }

        //carta zombie
        this.e.dibujarImagen(cartaZombie, xZombie, yZombie, 0, 0.095);     // Carta de zombie
        
        //barras de carga
        dibujarBarra(xPlanta, yPlanta + 40, 80, 6, progresoPlanta); // Barra de carga para planta
        dibujarBarra(xNuez, yNuez + 40, 80, 6, progresoNuez);       // Barra de carga para nuez
        dibujarBarra(xPapa, yPapa + 40, 80, 6, progresoPapa);       // Barra de carga para papa

    }

    private void dibujarBarra(int x, int y, int ancho, int alto, double progreso) {
        progreso = Math.max(0, Math.min(1, progreso)); // Asegurar que el progreso esté entre 0 y 1
        e.dibujarRectangulo(x, y, ancho, alto, 0, Color.RED);   //fondo rojo cuando no hay progreso

        // Dibujar la barra de progreso (verde)
        int anchoProgreso = (int)(ancho * progreso);            // Calcular el ancho de la barra de progreso

        //rectangulos en entorno centrados
        int xProgreso = x - (ancho - anchoProgreso) / 2;        // Calcular la posición X del rectángulo de progreso
        e.dibujarRectangulo(xProgreso, y, anchoProgreso, alto, 0, Color.GREEN); // Dibujar el rectángulo de progreso
    }
}

