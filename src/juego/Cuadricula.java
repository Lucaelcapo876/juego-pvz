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
	  this.ocupado = new boolean[8][5];
	  for(int j=0;j< 8;j++) {
			for(int i=0; i < 5; i++) {
				this.ocupado[j][i]= false;
				if(j == 0) {
					this.ocupado[j][i] = true;
					
				}
			}
		}
  }
  public void dibujar() {
	  Image cualquiera;
	  for(int ih=0; ih < 8; ih++) {
		  for(int iv=0; iv < 5;iv++) {
			  if((ih+iv)%2 == 0) {
				  cualquiera=clara;
			  }
			  else {
				  cualquiera=oscura; 
			  }
			  e.dibujarImagen(cualquiera, this.corX[ih], this.corY[iv],0,this.escala);
		  }
	  }
  }
  
  public double distancia(double x1, double y1, double x2, double y2) {
		return Math.sqrt( (x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2) );
	}
  
  public Point cercano(double xM, double yM) {							// Devuelve la posiciÃ³n (columna, fila) mÃ¡s cercana a las coordenadas dadas
		int im =4;														// Ã�ndice de la fila mÃ¡s cercana
		int jm =7;														// Ã�ndice de la columna mÃ¡s cercana
		double distanciaM = distancia(xM,yM,corX[jm],corY[im]);			// Distancia mÃ­nima inicializada a la distancia de la Ãºltima celda
		for(int j=1;j< 8;j++) {											// Recorre las columnas
			for(int i=0; i < 5; i++) {									// Recorrre las filas
				if(distancia(xM,yM,corX[j],corY[i]) < distanciaM) {		// Si la distancia a la celda actual es menor que la distancia mÃ­nima
					im = i;													// Actualiza el Ã­ndice de la fila mÃ¡s cercana
					jm = j;													// Actualiza el Ã­ndice de la columna mÃ¡s cercana
					distanciaM = distancia(xM,yM,corX[j],corY[i]);			// Actualiza la distancia mÃ­nima
				}
			}
		}
		return new Point(jm,im);								// Retorna la posiciÃ³n (columna, fila) mÃ¡s cercana
	}
	
	public Point cercanoL(double xM, double yM) {
		int im =0;
		int jm =0;
		for(int j=1;j< 8;j++) {
			for(int i=0; i < 5; i++) {
				if(!ocupado[j][i]) {
					im = i;
					jm = j;
					break;
				}
			}
		}
		double distanciaM = distancia(xM,yM,corX[jm],corY[im]);
		for(int j=1;j< 8;j++) {
			for(int i=0; i < 5; i++) {
				if(distancia(xM,yM,corX[j],corY[i]) < distanciaM && !ocupado[j][i]) {
					im = i;
					jm = j;
					distanciaM = distancia(xM,yM,corX[j],corY[i]);
				}
			}
		}
		return new Point(jm,im);
	}
  
	public void dibujarPantallaVictoria(int tiempoJuego, int enemigosEliminados) {
	      this.e.dibujarRectangulo(this.e.ancho() / 2, this.e.alto() / 2, this.e.ancho(), this.e.alto(), 0, Color.BLACK);
	      
	      this.e.cambiarFont("Niagara Engraved", 250, Color.GREEN);
	      this.e.escribirTexto("¡GANASTE!", 115, 290);
	      
	      int segundos = tiempoJuego / 60;
	      this.e.cambiarFont("Niagara Engraved", 80, Color.WHITE);
	      this.e.escribirTexto("Tiempo: " + segundos + "s", 290, 363);
	      this.e.escribirTexto("Enemigos eliminados: " + enemigosEliminados, 200, 440);
	  }
	
	public void dibujarPantallaDerrota() {
	      this.e.dibujarRectangulo(this.e.ancho() / 2, this.e.alto() / 2, this.e.ancho(), this.e.alto(), 0, Color.BLACK);
	      
	      this.e.cambiarFont("Niagara Engraved", 250, Color.RED);

	      this.e.escribirTexto("¡PERDISTE!", 110, 290);

	  }
}






