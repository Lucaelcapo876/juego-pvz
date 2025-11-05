package juego;

import java.awt.Image;
import java.awt.Point;
import java.awt.Color;
import entorno.Entorno;
import entorno.Herramientas;

public class Cuadricula {
  double x,y, escala;
  Entorno e;
  Image clara, oscura;
  int[] corX, corY;
  boolean[][] ocupado;

	public Cuadricula(double x, double y, Entorno e) {
	  this.x=x;
	  this.y=y;
	  this.e=e;
	  clara=Herramientas.cargarImagen("claro.png");
	  oscura=Herramientas.cargarImagen("oscuro.png");
	  this.escala=0.10
			  ;
	  int[]aux1= {150, 250, 350, 450, 550};
	  int[]aux2= {50, 150, 250, 350, 450, 550, 650, 750};
	  corX=aux2;
	  corY=aux1;
	  this.ocupado = new boolean[8][5];					// crea ocupo de 8 columnas y 5 filas
	  for(int j=0;j< 8;j++) {							// recorre las columnas
			for(int i=0; i < 5; i++) {					// recorre las filas
				this.ocupado[j][i]= false; 				// inicializa todas las posiciones como libres
				if(j == 0) {							// si es la primera columna
					this.ocupado[j][i] = true;			// la marca como ocupada (no se puede plantar ahi)
					
				}
			}
		}
  }
	
 	public void dibujar() {		//dibuja la cuadricula en el entorno
	  Image cualquiera;				//imagen auxiliar para alternar entre clara y oscura
	  for(int ih=0; ih < 8; ih++) {		// recorre las columnas
		  for(int iv=0; iv < 5;iv++) {	// recorre las filas
			  if((ih+iv)%2 == 0) {			//si la suma de los indices es par, dibuja la imagen clara
				  cualquiera=clara;			//cualquiera toma la imagen clara
			  }
			  else {						//si la suma de los indices es impar, dibuja la imagen oscura	
				  cualquiera=oscura; 		//cualquiera toma la imagen oscura
			  }
			  e.dibujarImagen(cualquiera, this.corX[ih], this.corY[iv],0,this.escala);
		  }
	  }
  }

	public double distancia(double x1, double y1, double x2, double y2) {
		return Math.sqrt( (x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2) );
	}

  	public Point cercano(double xM, double yM) {						// Devuelve la posición (columna, fila) más cercana a las coordenadas dadas
		int ifil =4;														// Índice de la fila más cercana
		int icol =7;														// Índice de la columna más cercana
		double distanciaM = distancia(xM,yM,corX[icol],corY[ifil]);			// Distancia mínima inicializada en la distancia a la casilla (7,4)
		for(int j=1;j< 8;j++) {											// Recorre las columnas
			for(int i=0; i < 5; i++) {										// Recorrre las filas
				if(distancia(xM,yM,corX[j],corY[i]) < distanciaM) {				// Si la distancia a la casilla actual es menor que la distancia mínima
					ifil = i;															// Actualiza el índice de la fila más cercana
					icol = j;															// Actualiza el índice de la columna más cercana
					distanciaM = distancia(xM,yM,corX[j],corY[i]);					// Actualiza la distancia mínima
				}
			}
		}
		return new Point(icol,ifil);								// Retorna la posición (columna, fila) más cercana
	}
	
	public Point cercanoLibre(double xM, double yM) {						// Devuelve la posición (columna, fila) más cercana a las coordenadas dadas que no esté ocupada
		int ifil =0;														// Índice de la fila más cercana
		int icol =0;														// Índice de la columna más cercana	
		for(int j=1;j< 8;j++) {												// Recorre las columnas
			for(int i=0; i < 5; i++) {										// Recorrre las filas
				if(!ocupado[j][i]) {											// Si la casilla actual no está ocupada
					ifil = i;														// Actualiza el índice de la fila más cercana
					icol = j;														// Actualiza el índice de la columna más cercana
					break;															// Sale del bucle interno
				}
			}
		}
		double distanciaM = distancia(xM,yM,corX[icol],corY[ifil]);		// Distancia mínima inicializada en la distancia a la primera casilla libre encontrada
		for(int j=1;j< 8;j++) {											// Recorre las columnas
			for(int i=0; i < 5; i++) {									// Recorrre las filas
				if(distancia(xM,yM,corX[j],corY[i]) < distanciaM && !ocupado[j][i]) {	// Si la distancia a la casilla actual es menor que la distancia mínima y la casilla no está ocupada
					ifil = i;												// Actualiza el índice de la fila más cercana
					icol = j;												// Actualiza el índice de la columna más cercana
					distanciaM = distancia(xM,yM,corX[j],corY[i]);			// Actualiza la distancia mínima
				}
			}
		}
		return new Point(icol,ifil);								// Retorna la posición (columna, fila) más cercana y libre
	}

	public void dibujarPantallaVictoria(int tiempoJuego, int enemigosEliminados) {
		this.e.dibujarRectangulo(this.e.ancho() / 2, this.e.alto() / 2, this.e.ancho(), this.e.alto(), 0, Color.BLACK);

		this.e.cambiarFont("Niagara Engraved", 250, Color.GREEN);
		this.e.escribirTexto("¡GANASTE!", 110, 290);

		int segundos = tiempoJuego / 60;
		this.e.cambiarFont("Niagara Engraved", 80, Color.WHITE);
		this.e.escribirTexto("Tiempo: " + segundos + "s", 290, 363);
		this.e.escribirTexto("Enemigos eliminados: " + enemigosEliminados, 200, 440);
	}
	
	public void dibujarPantallaDerrota() {
		this.e.dibujarRectangulo(this.e.ancho() / 2, this.e.alto() / 2, this.e.ancho(), this.e.alto(), 0, Color.BLACK);

		this.e.cambiarFont("Niagara Engraved", 250, Color.RED);
		this.e.escribirTexto("¡PERDISTE!", 80, 290);

	}
}






