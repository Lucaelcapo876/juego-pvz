package juego;

import entorno.Entorno;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego
{
	// Variables de instancia
	private Entorno entorno;
	Cuadricula cua;
	Regalo[] regalos;
	Planta[]plantas;
	Zombie[] zombies;
	Proyectil[] proyectiles;
	Nuez[] nueces;
	BarraSup estadoHud; // Barra de estado superior
	
	// Variables de estado del juego
	int estadoJuego; 
	int jugando = 0; // Estado: jugando
	int ganado = 1;  // Estado: gano
	int perdido = 2; // Estado: perdio
	
	// Contadores del juego
	int totalEnemigos;
	int enemigosEliminados;
	int enemigosRestantesPorCrear;
	int tiempoJuego;
	
	// Cooldowns
	int ticksProximaPlanta;
	int cooldownPlanta = 100;
	int ticksProximaNuez;
	int cooldownNuez = 500;
	
	// ...

	// Constructor del Juego
	Juego()
	{
		// Inicializa el entorno (la ventana)
		this.entorno = new Entorno(this, "Proyecto para TP", 800, 600);
		
		// Inicializa la cuadricula
		cua=new Cuadricula(50,150,entorno);
		
		// Inicializa los regalos
		regalos=new Regalo[5];
		for(int i=0; i < 5; i++) {
			regalos[i]=new Regalo(50, 150+i*100,entorno);
		}
		
		// Inicializa los arrays de juego
		plantas=new Planta[15];
		plantas[0]=new Planta(50,50,entorno); // Crea la primera planta (en la barra)
		zombies = new Zombie[15];
		proyectiles = new Proyectil[50];
		nueces = new Nuez[15];
		nueces[0] = new Nuez(100, 50, entorno); // Crea la primera nuez (en la barra)
		
		// Inicializa la barra de estado
		this.estadoHud = new BarraSup(this.entorno);
		
		// Valores iniciales del juego
		this.estadoJuego = jugando;
		this.totalEnemigos = 50;
		this.enemigosEliminados = 0;
		this.enemigosRestantesPorCrear = this.totalEnemigos;
		this.tiempoJuego = 0;
		this.ticksProximaPlanta = 0;
		this.ticksProximaNuez = 0;
		
		
		// Inicializar lo que haga falta para el juego
		// ...

		// Inicia el juego!
		this.entorno.iniciar();
	}

	public double distancia(double x1, double y1, double x2, double y2) {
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
		if (this.estadoJuego == ganado) { 
			cua.dibujarPantallaVictoria(this.tiempoJuego, this.enemigosEliminados);
			return;
		}
		
		if (this.estadoJuego == perdido) { 
			cua.dibujarPantallaDerrota(); 
			return;
		}
		
		// Si sigue jugando, incrementa el tiempo
		this.tiempoJuego++;

		cua.dibujar();
		
		for(Regalo r:this.regalos) {
			r.dibujar();
		}
		
		this.estadoHud.dibujar(this.tiempoJuego, this.enemigosEliminados, this.totalEnemigos - this.enemigosEliminados);
		

		// Dibuja las plantas y maneja sus disparos
		for(int ite=0;ite < plantas.length;ite ++ ) {
			if(plantas[ite] != null) { // Si la planta existe
				plantas[ite].dibujar(); // La dibuja
				
				// Revisa si la planta puede disparar
				Proyectil nuevoProyectil = null;
				if (plantas[ite].plantada && hayZombieEnFila(plantas[ite])) {
					nuevoProyectil = plantas[ite].tickDisparo(); // Intenta disparar
				}
				
				// Si la planta disparo, agrega el proyectil al arreglo
				if (nuevoProyectil != null) {
			        for (int p = 0; p < proyectiles.length; p++) {
			            if (proyectiles[p] == null) { // Busca un lugar vacio
			                proyectiles[p] = nuevoProyectil; // Guarda el proyectil
			                break; // Sale del bucle de proyectiles
			            }
			        }
			    }
			}
		}
		
		// Mueve y dibuja los proyectiles
		for (int p = 0; p < proyectiles.length; p++) {
		    if (proyectiles[p] != null) { // Si el proyectil existe
		        proyectiles[p].mover(); // Lo mueve
		        proyectiles[p].dibujar(entorno); // Lo dibuja

				// Si el proyectil sale de la pantalla, lo elimina
		        if (proyectiles[p].getX() > entorno.ancho()) {
		            proyectiles[p] = null;
		        }
		    }
		}

		// Revisa colisiones entre zombies y plantas (zombie come planta)
		for (int z = 0; z < zombies.length; z++) {
		    if (zombies[z] != null) { // Si el zombie existe
		        for (int pl = 0; pl < plantas.length; pl++) {
		            if (plantas[pl] != null && plantas[pl].plantada) { // Si la planta existe y esta plantada
						// Si el zombie esta en contacto con la planta
		                if (distancia(zombies[z].x, zombies[z].y, plantas[pl].x, plantas[pl].y) < 25) {
		                    int indiceX = cua.cercano(plantas[pl].x, plantas[pl].y).x;
		                    int indiceY = cua.cercano(plantas[pl].x, plantas[pl].y).y;
		                    cua.ocupado[indiceX][indiceY] = false; // Marca la celda como desocupada
		                    plantas[pl] = null;	// Elimina la planta
		                }
		            }
		        }
		    }
		}
		

		// Reviso si se presiono el boton izquierdo del mouse (para seleccionar)
		if(entorno.sePresionoBoton(entorno.BOTON_IZQUIERDO)) {	
			for(int ite=0; ite < plantas.length; ite ++) {
				if(plantas[ite] != null) {
					// Si el mouse esta encima de la planta
					if(plantas[ite].encima(entorno.mouseX(),entorno.mouseY())){
						plantas[ite].seleccionada=true; // Selecciona la planta
					}
					else {
						plantas[ite].seleccionada=false; // Deselecciona la planta
					}
				}
			}
		}

		// Reviso si se esta presionando el boton izquierdo (para arrastrar)
		if(entorno.estaPresionado(entorno.BOTON_IZQUIERDO)) {
			for(int ite=0; ite < plantas.length;ite++) {
				if(plantas[ite] != null && plantas[ite].seleccionada) { // Si la planta existe y esta seleccionada
					int indiceX = cua.cercano(entorno.mouseX(), entorno.mouseY()).x;
					int indiceY = cua.cercano(entorno.mouseX(), entorno.mouseY()).y;
					plantas[ite].arrastrar(entorno.mouseX(), entorno.mouseY()); // La planta sigue al mouse
					
					if(plantas[ite].plantada) // Si la planta ya estaba plantada
						cua.ocupado[indiceX][indiceY] = false; // Desocupa la celda vieja (mientras arrastra)
				}
			}
		}

		// Reviso si se levanto el boton izquierdo (para plantar)
		if(entorno.seLevantoBoton(entorno.BOTON_IZQUIERDO)) {
			for(int ite=0; ite < this.plantas.length;ite++) {
				if (plantas[ite] != null) {
					if(plantas[ite].seleccionada) { // Si habia una planta seleccionada
						// Si la suelta en la barra superior (y no estaba plantada)
						if(entorno.mouseY() < 70 && !plantas[ite].plantada ) {
							plantas[ite].arrastrar(50, 50);	// Vuelve la planta a su posicion inicial
						}
						else { // Si la suelta en la cuadricula
							int indiceX = cua.cercanoL(entorno.mouseX(), entorno.mouseY()).x;
							int indiceY = cua.cercanoL(entorno.mouseX(), entorno.mouseY()).y;
							
							if(cua.ocupado[indiceX][indiceY]) { // Si la celda esta ocupada
								return; // No hace nada (deberia devolver la planta a su origen)
							}
							
							// Planta la planta en la celda
							plantas[ite].arrastrar(cua.corX[indiceX],cua.corY[indiceY]); // Mueve la planta al centro de la celda
							cua.ocupado[indiceX][indiceY] = true; // Marca la celda como ocupada
							plantas[ite].plantada = true; // Marca la planta como plantada
							
							// Inicia el cooldown para la proxima planta
							this.ticksProximaPlanta = this.tiempoJuego + cooldownPlanta; 
						}
					}
				}
			}
		}
		
		// Reviso colisiones entre proyectiles y zombies
		for (int p = 0; p < proyectiles.length; p++) {
		    if (proyectiles[p] != null) { // Si el proyectil existe
		        for (int z = 0; z < zombies.length; z++) {
		            if (zombies[z] != null) { // Si el zombie existe
		                
						// Si el proyectil colisiona con el zombie
		                if (distancia(proyectiles[p].getX(), proyectiles[p].getY(), zombies[z].x, zombies[z].y) < 20) {
		                    proyectiles[p] = null; // Elimina el proyectil
		                    zombies[z].vida--; // El zombie recibe daño

		                    if (zombies[z].vida <= 0) { // Si el zombie muere
		                        zombies[z] = null; // Elimina el zombie
		                        this.enemigosEliminados++; // Suma un enemigo eliminado
		                    }
		                    break; // El proyectil no puede golpear a mas zombies
		                }
		            }
		        }
		    }
		}

		// Movimiento de plantas con las flechas del teclado
		for(int ite=0; ite < plantas.length;ite++) {
			if(plantas[ite] != null) {
				// Mover ARRIBA
				if(entorno.sePresiono(entorno.TECLA_ARRIBA)){
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada) {
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;
						// Si no esta en el borde y la celda de arriba esta libre
						if(indiceY >= 1 && !this.cua.ocupado[indiceX][indiceY-1]) {
							this.cua.ocupado[indiceX][indiceY] = false; // Libera celda actual
							this.cua.ocupado[indiceX][indiceY-1] = true; // Ocupa celda nueva
							this.plantas[ite].y -= 100 ; // Mueve la planta
						}
					}
				}

				// Mover ABAJO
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

				// Mover DERECHA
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

				// Mover IZQUIERDA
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
		
		// Mueve y dibuja los zombies
		for (int i = 0; i < this.zombies.length; i++) {
			if (this.zombies[i] != null) { // Si el zombie existe
				this.zombies[i].mover(); // Lo mueve
				this.zombies[i].dibujar(); // Lo dibuja
				
				if (this.zombies[i].x < 0) { // Si el zombie sale de la pantalla (llego a la casa)
					this.zombies[i] = null; // Lo elimina
				}
			}
		}
		
		// Crear nuevos zombies
		// Si aun quedan enemigos por crear y se da la probabilidad
		if (this.enemigosRestantesPorCrear > 0 && Math.random() < 0.009) {	
			crearZombie(); // Llama al metodo para crear un zombie
		}

		// Crear nuevas plantas si no hay plantas no plantadas (en la barra)
		if(!plantasNoPlantadas(this.plantas) && this.tiempoJuego >= this.ticksProximaPlanta) {	
			crearPlanta(this.plantas); // Llama al metodo para crear una planta
		}
		
		// Chequeos de fin de juego
		chequearDerrota();
		chequearVictoria();

	}


	// Verifica si hay plantas no plantadas (en la barra superior)
	public boolean plantasNoPlantadas(Planta[] pl) {
		for(Planta p:pl) {
			if(p != null && !p.plantada) { // Si la planta existe y no esta plantada
				return true; // Hay plantas esperando
			}
		}
		return false; // No hay plantas esperando
	}

	// Crea una nueva planta en el arreglo de plantas (en la barra)
	private void crearPlanta(Planta[] pl) {
		for(int x=0; x < pl.length;x++) { // Recorre el arreglo de plantas
			if(pl[x] == null) { // Si hay un espacio vacio
				pl[x] = new Planta(50,50,entorno); // Crea una nueva planta en la posicion inicial
				return; // Termina
			}
		}
	}
	
	// Crea un nuevo zombie en el arreglo de zombies
	private void crearZombie() {
		for (int i = 0; i < this.zombies.length; i++) {
			if (this.zombies[i] == null) { // Busca un espacio vacio
				double x = entorno.ancho() + 50; // Posicion X (fuera de pantalla)
				int filaAleatoria = (int)(Math.random() * 5); // Fila aleatoria (0 a 4)
				double y = this.cua.corY[filaAleatoria]; // Posicion Y de la fila
				int vida = 2;
				this.zombies[i] = new Zombie(x, y, vida, this.entorno); // Crea el zombie
				this.enemigosRestantesPorCrear--; // Resta un enemigo por crear
				return; // Termina
			}
		}
	}
	
	// Verifica si hay un zombie en la misma fila que la planta
	private boolean hayZombieEnFila(Planta p) {
		int filaPlanta = cua.cercano(p.x, p.y).y; // Fila de la planta
		for(Zombie z:this.zombies) { // Reviso todos los zombies
			if(z != null) { // Si el zombie existe
				int filaZombie = cua.cercano(z.x, z.y).y; // Fila del zombie
				// Si el zombie esta en la misma fila Y adelante de la planta
				if(filaZombie == filaPlanta && z.x > p.x) {
					return true; // Hay un zombie
				}
			}
		}
		return false; // No hay zombies en esa fila
	}

	@SuppressWarnings("unused") // Suprime warnings (avisos) de codigo no usado


	// Metodo principal que inicia el juego
	public static void main(String[] args) {
		Juego juego = new Juego(); // Crea el juego
	}
	
	// Verifica si el jugador perdio
	private void chequearDerrota() {
		for (int z = 0; z < zombies.length; z++) { // Recorre los zombies
		    if (zombies[z] != null) { // Si el zombie existe
		        if (zombies[z].x < 60) { // Si el zombie llega a la casa (columna 0)
		            this.estadoJuego = perdido; // El jugador perdio
		            return; // El juego termino
		        }
		    }
		}
	}
	
	// Verifica si el jugador gano
	private void chequearVictoria() {
		if (this.enemigosEliminados >= this.totalEnemigos) { // Si se eliminaron todos los enemigos
			this.estadoJuego = ganado; // El jugador gano
		}
	}
}