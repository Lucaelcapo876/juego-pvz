package juego;

import entorno.Entorno;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego
{
	private Entorno entorno;
	Cuadricula cua;
	Regalo[] regalos;
	Planta[]plantas;
	Zombie[] zombies;
	Proyectil[] proyectiles;
	BarraSup estadoHud;
	int estadoJuego; 
	int JUGANDO = 0;
	int GANADO = 1;
	int PERDIDO = 2;
	
	int totalEnemigos;
	int enemigosEliminados;
	int enemigosRestantesPorCrear;
	int tiempoJuego;
	
	// ...

	Juego()
	{
		this.entorno = new Entorno(this, "Proyecto para TP", 800, 600);
		cua=new Cuadricula(50,150,entorno);
		regalos=new Regalo[5];
		for(int i=0; i < 5; i++) {
			regalos[i]=new Regalo(50, 150+i*100,entorno);
		}
		plantas=new Planta[15];
		plantas[0]=new Planta(50,50,entorno);		
		zombies = new Zombie[15];
		proyectiles = new Proyectil[50];

		this.estadoHud = new BarraSup(this.entorno);
		
		this.estadoJuego = JUGANDO;
		this.totalEnemigos = 10;
		this.enemigosEliminados = 0;
		this.enemigosRestantesPorCrear = this.totalEnemigos;
		this.tiempoJuego = 0;
		
		
		// Inicializar lo que haga falta para el juego
		// ...

		// Inicia el juego!
		this.entorno.iniciar();
	}

	private double distancia(double x1, double y1, double x2, double y2) {
	    return Math.sqrt((x1 - x2) * (x1 - x2) + (y1 - y2) * (y1 - y2));
	}
	
	
	/**
	 * Durante el juego, el método tick() será ejecutado en cada instante y 
	 * por lo tanto es el método más importante de esta clase. Aquí se debe 
	 * actualizar el estado interno del juego para simular el paso del tiempo 
	 * (ver el enunciado del TP para mayor detalle).
	 */
	public void tick()
	{
		if (this.estadoJuego == GANADO) {
			cua.dibujarPantallaVictoria(this.tiempoJuego, this.enemigosEliminados);
			return;
		}
		
		if (this.estadoJuego == PERDIDO) {
			cua.dibujarPantallaDerrota();
			return;
		}
		
		this.tiempoJuego++;
		
		cua.dibujar();
		for(Regalo r:this.regalos) {
			r.dibujar();

		}
		
		this.estadoHud.dibujar(this.tiempoJuego, this.enemigosEliminados);
		

		for(int ite=0;ite < plantas.length;ite ++ ) {
			if(plantas[ite] != null) {
				plantas[ite].dibujar();
				
				// Llama al método tickDisparo() de la planta
				Proyectil nuevoProyectil = plantas[ite].tickDisparo();
				
				if (nuevoProyectil != null) {
			        for (int p = 0; p < proyectiles.length; p++) {
			            if (proyectiles[p] == null) {
			                proyectiles[p] = nuevoProyectil;
			                break;
			            }
			        }
			    }
			}
		}
		
		for (int z = 0; z < zombies.length; z++) {
		    if (zombies[z] != null) {
		        for (int pl = 0; pl < plantas.length; pl++) {
		            if (plantas[pl] != null && plantas[pl].plantada) {
		                if (distancia(zombies[z].x, zombies[z].y, plantas[pl].x, plantas[pl].y) < 25) {
		                    int indiceX = cua.cercano(plantas[pl].x, plantas[pl].y).x;
		                    int indiceY = cua.cercano(plantas[pl].x, plantas[pl].y).y;
		                    cua.ocupado[indiceX][indiceY] = false; 
		                    
		                    plantas[pl] = null;
		                }
		            }
		        }
		    }
		}
		
		for (int p = 0; p < proyectiles.length; p++) {
		    if (proyectiles[p] != null) {
		        proyectiles[p].mover();
		        proyectiles[p].dibujar(entorno);
		        
		        if (proyectiles[p].getX() > entorno.ancho()) {
		            proyectiles[p] = null;
		        }
		    }
		}

		if(entorno.sePresionoBoton(entorno.BOTON_IZQUIERDO)) {
			for(int ite=0; ite < plantas.length; ite ++) {
				if(plantas[ite] != null) {
					if(plantas[ite].encima(entorno.mouseX(),entorno.mouseY())){
						plantas[ite].seleccionada=true;
					}
					else {
						plantas[ite].seleccionada=false;
					}
				}
			}
		}


		if(entorno.estaPresionado(entorno.BOTON_IZQUIERDO)) {
			for(int ite=0; ite < plantas.length;ite++) {

				if(plantas[ite] != null && plantas[ite].seleccionada) {
					int indiceX = cua.cercano(entorno.mouseX(), entorno.mouseY()).x;
					int indiceY = cua.cercano(entorno.mouseX(), entorno.mouseY()).y;
					plantas[ite].arrastrar(entorno.mouseX(), entorno.mouseY());
					cua.ocupado[indiceX][indiceY] = false;
				}
			}
		}


		if(entorno.seLevantoBoton(entorno.BOTON_IZQUIERDO)) {
			for(int ite=0; ite < this.plantas.length;ite++) {
				if (plantas[ite] != null) {
					if(plantas[ite].seleccionada) {
						if(entorno.mouseY() < 70 && !plantas[ite].plantada ) {
							plantas[ite].arrastrar(50, 50);

						}else {
							int indiceX = cua.cercanoL(entorno.mouseX(), entorno.mouseY()).x;
							int indiceY = cua.cercanoL(entorno.mouseX(), entorno.mouseY()).y;
							if(cua.ocupado[indiceX][indiceY]) {
								return;
							}
							plantas[ite].arrastrar(cua.corX[indiceX],cua.corY[indiceY]);
							cua.ocupado[indiceX][indiceY] = true;
							plantas[ite].plantada = true;
						}
					}

				}
			}
		}
		
		for (int p = 0; p < proyectiles.length; p++) {
		    if (proyectiles[p] != null) {
		        for (int z = 0; z < zombies.length; z++) {
		            if (zombies[z] != null) {
		                // Radio de colision
		                if (distancia(proyectiles[p].getX(), proyectiles[p].getY(), zombies[z].x, zombies[z].y) < 20) {
		                    proyectiles[p] = null;
		                    zombies[z].vida--; // El zombie recibe daño

		                    if (zombies[z].vida <= 0) {
		                        zombies[z] = null; // El zombie muere
		                        this.enemigosEliminados++;
		                    }
		                    break;
		                }
		            }
		        }
		    }
		}


		for(int ite=0; ite < plantas.length;ite++) {
			if(plantas[ite] != null) {
				if(entorno.sePresiono(entorno.TECLA_ARRIBA)){

					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada) {
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;
						if(indiceY >= 1 && !this.cua.ocupado[indiceX][indiceY-1]) {

							this.cua.ocupado[indiceX][indiceY] = false;
							this.cua.ocupado[indiceX][indiceY-1] = true;
							this.plantas[ite].y -= 100 ;
						}
					}
				}

				if(entorno.sePresiono(entorno.TECLA_ABAJO)){
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada ) {
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;
						if(indiceY <= 3 && !this.cua.ocupado[indiceX][indiceY+1]) {

							this.cua.ocupado[indiceX][indiceY] = false;
							this.cua.ocupado[indiceX][indiceY+1] = true;
							this.plantas[ite].y += 100 ;
						}
					}	
				}

				if(entorno.sePresiono(entorno.TECLA_DERECHA)) {
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada) {
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;
						if(indiceX <= 6 && !this.cua.ocupado[indiceX+1][indiceY]) {

							this.cua.ocupado[indiceX][indiceY] = false;
							this.cua.ocupado[indiceX+1][indiceY] = true;
							this.plantas[ite].x += 100 ;
						}

					}
				}

				if(entorno.sePresiono(entorno.TECLA_IZQUIERDA)) {
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada) {
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;
						if(indiceX > 1 && !this.cua.ocupado[indiceX-1][indiceY]) {

							this.cua.ocupado[indiceX][indiceY] = false;
							this.cua.ocupado[indiceX-1][indiceY] = true;
							this.plantas[ite].x -= 100 ;
						}
					}	
				}
			}
		}
		
		for (int i = 0; i < this.zombies.length; i++) {
			if (this.zombies[i] != null) {
				this.zombies[i].mover();
				this.zombies[i].dibujar();
				
				if (this.zombies[i].x < 0) {
					this.zombies[i] = null;
				}
			}
		}
		
		if (Math.random() < 0.009) {
			crearZombie();
		}

		if(!plantasNoPlantadas(this.plantas)) {
			crearPlanta(this.plantas);
		}
		
		chequearDerrota();
		chequearVictoria();
	}

	public boolean plantasNoPlantadas(Planta[] pl) {
		for(Planta p:pl) {
			if(p != null && !p.plantada) {
				return true;
			}
		}
		return false;
	}

	private void crearPlanta(Planta[] pl) {

		for(int x=0; x < pl.length;x++) {
			if(pl[x] == null) {
				pl[x] = new Planta(50,50,entorno);
				return;
			}
		}
	}
	
	private void crearZombie() {
		for (int i = 0; i < this.zombies.length; i++) {
			if (this.zombies[i] == null) {
				double x = entorno.ancho() + 50;
				int filaAleatoria = (int)(Math.random() * 5);
				double y = this.cua.corY[filaAleatoria];
				int vida = 2;
				this.zombies[i] = new Zombie(x, y, vida, this.entorno);
				this.enemigosRestantesPorCrear--;
				return;
			}
		}
	
	
		for (int z = 0; z < zombies.length; z++) {
		    if (zombies[z] != null) {
		        for (int pl = 0; pl < plantas.length; pl++) {
		            if (plantas[pl] != null && plantas[pl].plantada) {
		                if (distancia(zombies[z].x, zombies[z].y, plantas[pl].x, plantas[pl].y) < 25) {
		                    int indiceX = cua.cercano(plantas[pl].x, plantas[pl].y).x;
		                    int indiceY = cua.cercano(plantas[pl].x, plantas[pl].y).y;
		                    cua.ocupado[indiceX][indiceY] = false; 
		                    plantas[pl] = null;
		                }
		            }
		        }
		    }
		}
	}
	
	
	
	@SuppressWarnings("unused")
	public static void main(String[] args)
	{
		Juego juego = new Juego();
	}
	
	private void chequearDerrota() {
		for (int z = 0; z < zombies.length; z++) {
		    if (zombies[z] != null) {
		        if (zombies[z].x < 60) {
		            this.estadoJuego = PERDIDO;
		            return; // El juego termino
		        }
		    }
		}
	}
	private void chequearVictoria() {
		if (this.enemigosEliminados >= this.totalEnemigos) {
			this.estadoJuego = GANADO;
		}
	}
}