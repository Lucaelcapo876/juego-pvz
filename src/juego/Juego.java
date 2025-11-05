package juego;

import entorno.Entorno;
import entorno.InterfaceJuego;

public class Juego extends InterfaceJuego
{
	// Variables de instancia
	private Entorno entorno;
	Cuadricula cua;
	Regalo[] regalos;
	Planta[] plantas;
	Zombie[] zombies;
	Proyectil[] proyectiles;
	Nuez[] nueces;
	Papa[] papas;
	Explosion[] explosiones;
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
	int cooldownNuez = 400;

	int ticksProximaPapa;
	int cooldownPapa = 50;

	// ...

	// Constructor del Juego
	Juego()
	{
		// Inicializa el entorno (la ventana)
		this.entorno = new Entorno(this, "lupino-mendoza-baez", 800, 600);
		// Inicializa la cuadricula
		cua=new Cuadricula(50,150,entorno);
		// Inicializa los regalos
		regalos=new Regalo[5];
		for(int i=0; i < 5; i++) {
			regalos[i]=new Regalo(50, 150+i*100,entorno);
		}
		
		// Inicializa los arrays de juego
		plantas=new Planta[15];						// Array de plantas
		plantas[0]=new Planta(50,50,entorno); // Crea la primera planta (se muestra en la barra)
		nueces = new Nuez[15];						// Array de nueces
		nueces[0] = new Nuez(150, 50, entorno); // Crea la primera nuez (se muestra en la barra)
		papas = new Papa[5];				// Array de papas
		papas[0] = new Papa(250, 50, entorno); // Crea la primera papa (se muestra en la barra)

		explosiones = new Explosion[20];	// Array de explosiones

		zombies = new Zombie[100];					// Array de zombies
		proyectiles = new Proyectil[50];			// Array de proyectiles
		
		// Inicializa la barra de estado
		this.estadoHud = new BarraSup(this.entorno);	// Barra de estado superior
		
		// Valores iniciales del juego
		this.estadoJuego = jugando;			// Estado inicial: jugando

		this.totalEnemigos = 100;			// Total de enemigos a crear
		this.enemigosEliminados = 0;		// Enemigos eliminados inicialmente en 0
		this.enemigosRestantesPorCrear = this.totalEnemigos;	// Enemigos restantes por crear
		this.tiempoJuego = 0;

		this.ticksProximaPlanta = 0;
		this.ticksProximaNuez = 0;
		this.ticksProximaPapa = 0;
		
		// Inicializar lo que haga falta para el juego
		// ...

		// Inicia el juego!
		this.entorno.iniciar();
	}


	// Método para calcular la distancia entre dos puntos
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
		
		if (this.estadoJuego == ganado) {												// Juego terminado - victoria
			cua.dibujarPantallaVictoria(this.tiempoJuego, this.enemigosEliminados);		// Mostrar pantalla de victoria
			return;
		}
		
		if (this.estadoJuego == perdido) {												// Juego terminado - derrota
			cua.dibujarPantallaDerrota();												// Mostrar pantalla de derrota
			return;
		}
		
		this.tiempoJuego++;						// Incrementa el tiempo de juego en cada tick
		
		// Dibuja la cuadricula
		cua.dibujar();							// Dibuja la cuadricula
		// Dibuja los regalos
		for(Regalo r:this.regalos) {			// Dibuja los regalos
			r.dibujar();						// Dibuja los regalos
		}
		

		// tiempo restante de cooldown en ticks (nunca negativo)
		int restaPlanta = Math.max(0, this.ticksProximaPlanta - this.tiempoJuego);		// tiempo restante para la proxima planta
		int restaNuez   = Math.max(0, this.ticksProximaNuez   - this.tiempoJuego);		// tiempo restante para la proxima nuez
		int restaPapa   = Math.max(0, this.ticksProximaPapa   - this.tiempoJuego);		// tiempo restante para la proxima papa
		// progreso 0..1 (1 listo, 0 bloqueado)	
		double progPlanta = 1.0 - (restaPlanta / (double) this.cooldownPlanta);				// progreso de la planta
		double progNuez   = 1.0 - (restaNuez   / (double) this.cooldownNuez);				// progreso de la nuez
		double progPapa   = 1.0 - (restaPapa   / (double) this.cooldownPapa);			// progreso de la papa
		// Determina si las cartas están disponibles
		boolean disponiblePlanta;
		if (plantasNoPlantadas(this.plantas)) {			// Si hay plantas no plantadas
			disponiblePlanta = true;					// La planta está disponible
		} 
		else {										// Si no hay plantas no plantadas
			disponiblePlanta = false;					// La planta no está disponible
		}
		boolean disponibleNuez;
		if (nuecesNoPlantadas(this.nueces)) {			// Si hay nueces no plantadas
			disponibleNuez = true;						// La nuez está disponible
		} 
		else {										// Si no hay nueces no plantadas
			disponibleNuez = false;						// La nuez no está disponible
		}
		boolean disponiblePapa;
		if (papasNoPlantadas(this.papas)) {			// Si hay papas no plantadas
			disponiblePapa = true;						// La papa está disponible
		} 
		else {										// Si no hay papas no plantadas
			disponiblePapa = false;						// La papa no está disponible
		}

		// Dibuja la barra de estado
		this.estadoHud.dibujar(this.tiempoJuego, this.enemigosEliminados, this.totalEnemigos - this.enemigosEliminados, progPlanta, progNuez, progPapa, disponiblePlanta, disponibleNuez, disponiblePapa); // Dibuja la barra de estado superior

		// Dibuja las plantas y maneja sus disparos
		for(int ite=0;ite < plantas.length;ite ++ ) {
			if(plantas[ite] != null) { // Si la planta existe
				plantas[ite].dibujar(); // La dibuja
				// Llama al método tickDisparo() de la planta
				Proyectil nuevoProyectil = null;	// Inicializa el nuevo proyectil
				if (plantas[ite].plantada && hayZombieEnFila(plantas[ite])) {	//si la planta está plantada y hay un zombie en su fila
					nuevoProyectil = plantas[ite].tickDisparo();	// Llama al método tickDisparo() de la planta
				}
				
				if (nuevoProyectil != null) {									// Si la planta disparó, agrega el proyectil al arreglo
			        for (int p = 0; p < proyectiles.length; p++) {			// Encuentra un espacio vacío en el arreglo de proyectiles
			            if (proyectiles[p] == null) {						// Si encuentra un espacio vacío
			                proyectiles[p] = nuevoProyectil;				// Agrega el nuevo proyectil
			                break;
			            }
			        }
			    }
			}
		}
		
		// Dibuja las nueces
		for(int ite=0;ite < nueces.length;ite ++ ) {
			if(nueces[ite] != null) { // Si la nuez existe
				nueces[ite].dibujar(); // La dibuja
			}
		}
		
		// Dibuja las papas
		for(int ite=0;ite < papas.length;ite ++ ) {
			if(papas[ite] != null) { // Si la papa existe
				papas[ite].dibujar(); // La dibuja
			}
		}


		// Mueve y dibuja los proyectiles
		for (int p = 0; p < proyectiles.length; p++) {				// Mueve y dibuja los proyectiles
		    if (proyectiles[p] != null) {							// Si el proyectil existe
		        proyectiles[p].mover();								// Mueve el proyectil
		        proyectiles[p].dibujar(entorno);					// Dibuja el proyectil

		        if (proyectiles[p].getX() > entorno.ancho()) {		// Si el proyectil sale de la pantalla, lo elimina
		            proyectiles[p] = null;							// Elimina el proyectil

		        }
		    }
		}

		// Revisa colisiones entre zombies y plantas
		for (int z = 0; z < zombies.length; z++) {					// Revisa cada zombie
		    if (zombies[z] != null) {								// Si el zombie existe
		        for (int pl = 0; pl < plantas.length; pl++) {			// Revisa cada planta	
		            if (plantas[pl] != null && plantas[pl].plantada) {		// Si la planta existe y está plantada
		                if (distancia(zombies[z].x, zombies[z].y, plantas[pl].x, plantas[pl].y) < 25) {		// Si el zombie está en contacto con la planta
		                    int indiceX = cua.cercano(plantas[pl].x, plantas[pl].y).x;						// Obtiene el índice X de la planta
		                    int indiceY = cua.cercano(plantas[pl].x, plantas[pl].y).y;						// Obtiene el índice Y de la planta
		                    cua.ocupado[indiceX][indiceY] = false; 											// Marca la casilla como desocupada
		                    plantas[pl] = null;																// Elimina la planta
						}
					}
				}
			}
		}
		
		// Revisa colisiones entre zombies y nueces
		for (int z = 0; z < zombies.length; z++) {				// Revisa cada zombie
		    if (zombies[z] != null) {								// Si el zombie existe
				for (int n = 0; n < nueces.length; n++) {			// Revisa cada nuez
					if (nueces[n] != null && nueces[n].plantada) {		// Si la nuez existe y está plantada
		        		if (distancia(zombies[z].x, zombies[z].y, nueces[n].x, nueces[n].y) < 20) {		// Si el zombie está en contacto con la nuez
							zombies[z].detener();														// El zombie se detiene
							nueces[n].recibirGolpe();													// La nuez recibe un golpe
							//System.out.println("Resistencia nuez: " + nueces[n].getResistencia());
							nueces[n].bajaCooldown();													// Baja el cooldown de la nuez
							// Si la nuez fue destruida
		            		if (nueces[n].fueDestruida()) {												// Si la nuez fue destruida
		                		int indiceX = cua.cercano(nueces[n].x, nueces[n].y).x;						// Obtiene el índice X de la nuez
		                		int indiceY = cua.cercano(nueces[n].x, nueces[n].y).y;						// Obtiene el índice Y de la nuez
		                		cua.ocupado[indiceX][indiceY] = false; 										// Marca la casilla como desocupada
		                		nueces[n] = null;															// Elimina la nuez
								zombies[z].mover();															// El zombie vuelve a moverse
		            		}
		        		}
		        	}
		    	}
			}
		}
		
		// Revisa colisiones entre zombies y las plantas papas explosivas
		for (int z = 0; z < zombies.length; z++) {					// Revisa cada zombie
			Zombie zb = zombies[z];							// Obtiene el zombie actual	

			if (zb != null) {								// Si el zombie existe
				for (int pa = 0; pa < papas.length; pa++) {			// Revisa cada planta papa explosiva
					Papa papa = papas[pa];					// Obtiene la planta explosiva actual
					if (papa != null && papa.plantada) {		// Si la explosiva existe y está plantada
						if (distancia(zb.x, zb.y, papa.x, papa.y) < 25) {		// Si el zombie está en contacto con la planta
							// casilla de la planta
							int indiceX = cua.cercano(papa.x, papa.y).x;			// Obtiene el índice X de la planta
							int indiceY = cua.cercano(papa.x, papa.y).y;			// Obtiene el índice Y de la planta

							// centro de la casilla en px
							double plantaX = cua.corX[indiceX];												// Obtiene la coordenada X de la planta
							double plantaY = cua.corY[indiceY];												// Obtiene la coordenada Y de la planta

							// crea explosion y la agrega al arreglo
							Explosion explosion = new Explosion(plantaX, plantaY, entorno); 			// Crea una explosión en la posición de la planta
							for (int e = 0; e < explosiones.length; e++) {
								if (explosiones[e] == null) {											// Busca un espacio vacío en el arreglo de explosiones
									explosiones[e] = explosion;										// Agrega la nueva explosión
									break;
								}
							}		
							// elimina zombies en el area de la explosion
							this.eliminarZombiesAlrededor(indiceX, indiceY, 1);					// Elimina zombies en el área de la explosión

							//borramos la planta papa explosiva y liberamos la casilla
							papas[pa] = null;														// Elimina la planta
							cua.ocupado[indiceX][indiceY] = false; 										// Marca la casilla como desocupada

							break;																		// Sale del ciclo de explosivas
						}
					}
				}
			}
		}
		
		// Reviso si se presionó el botón izquierdo del mouse
		if(entorno.sePresionoBoton(entorno.BOTON_IZQUIERDO)) {				// Si se presionó el botón izquierdo del mouse
			for(int ite=0; ite < plantas.length; ite ++) {						// Recorre las plantas
				if(plantas[ite] != null) {										// Si la planta existe y
					if(plantas[ite].encima(entorno.mouseX(),entorno.mouseY())){		// Si el mouse está encima de la planta
						plantas[ite].seleccionada=true;									// Selecciona la planta
					}
					else {															// Si no está encima
						plantas[ite].seleccionada=false;								// Deselecciona la planta
					}
				}
			}
			for(int ite=0; ite < nueces.length; ite ++) {						// Recorre las nueces
				if(nueces[ite] != null) {										// Si la nuez existe y
					if(nueces[ite].encima(entorno.mouseX(),entorno.mouseY())){		// Si el mouse está encima de la nuez
						nueces[ite].seleccionada=true;									// Selecciona la nuez
					}
					else {															// Si no está encima
						nueces[ite].seleccionada=false;								// Deselecciona la nuez
					}
				}
			}
			for(int ite=0; ite < papas.length; ite ++) {						// Recorre las explosivas
				if(papas[ite] != null) {										// Si la papa existe y
					if(papas[ite].encima(entorno.mouseX(),entorno.mouseY())){		// Si el mouse está encima de la papa
						papas[ite].seleccionada=true;									// Selecciona la papa
					}
					else {															// Si no está encima
						papas[ite].seleccionada=false;								// Deselecciona la papa
					}
				}
			}
		}

		// Reviso si se está presionando el botón izquierdo del mouse
		if(entorno.estaPresionado(entorno.BOTON_IZQUIERDO)) {				// Si se está presionando el botón izquierdo del mouse
			for(int ite=0; ite < plantas.length;ite++) {						// Recorre las plantas
				if(plantas[ite] != null && plantas[ite].seleccionada) {				// Si la planta existe y está seleccionada
					int indiceX = cua.cercano(entorno.mouseX(), entorno.mouseY()).x;	// Obtiene el índice más cercano en X
					int indiceY = cua.cercano(entorno.mouseX(), entorno.mouseY()).y;	// Obtiene el índice más cercano en Y
					plantas[ite].arrastrar(entorno.mouseX(), entorno.mouseY());			// Marca la casilla anterior como desocupada si la planta ya estaba plantada
					if(plantas[ite].plantada) {									// Si la planta ya estaba plantada
						cua.ocupado[indiceX][indiceY] = false;						// Marca la casilla anterior como desocupada
					}
				}
			}
			for(int ite=0; ite < nueces.length;ite++) {						// Recorre las nueces
				if(nueces[ite] != null && nueces[ite].seleccionada) {				// Si la nuez existe y está seleccionada
					int indiceX = cua.cercano(entorno.mouseX(), entorno.mouseY()).x;	// Obtiene el índice más cercano en X
					int indiceY = cua.cercano(entorno.mouseX(), entorno.mouseY()).y;	// Obtiene el índice más cercano en Y
					nueces[ite].arrastrar(entorno.mouseX(), entorno.mouseY());			// Marca la casilla anterior como desocupada si la nuez ya estaba plantada
					if(nueces[ite].plantada) {								// Si la nuez ya estaba plantada
						cua.ocupado[indiceX][indiceY] = false;						// Marca la casilla anterior como desocupada
					}
				}
			}
			for(int ite=0; ite < papas.length;ite++) {						// Recorre las papas
				if(papas[ite] != null && papas[ite].seleccionada) {				// Si la papa existe y está seleccionada
					int indiceX = cua.cercano(entorno.mouseX(), entorno.mouseY()).x;	// Obtiene el índice más cercano en X
					int indiceY = cua.cercano(entorno.mouseX(), entorno.mouseY()).y;	// Obtiene el índice más cercano en Y
					papas[ite].arrastrar(entorno.mouseX(), entorno.mouseY());			// Marca la casilla anterior como desocupada si la papa ya estaba plantada
					if(papas[ite].plantada) {								// Si la papa ya estaba plantada
						cua.ocupado[indiceX][indiceY] = false;						// Marca la casilla anterior como desocupada
					}
				}
			}
		}

		// Reviso si se levantó el botón izquierdo del mouse
		if(entorno.seLevantoBoton(entorno.BOTON_IZQUIERDO)) {				// Si se levantó el botón izquierdo del mouse
			for(int ite=0; ite < this.plantas.length;ite++) {					// Recorre las plantas
				if (plantas[ite] != null) {											// Si la planta existe y
					if(plantas[ite].seleccionada) {										// Si la planta está seleccionada y
						if(entorno.mouseY() < 70 && !plantas[ite].plantada ) {				// Si el mouse está en la barra superior y la planta no está plantada
							plantas[ite].arrastrar(50, 50);							// Vuelve la planta a su posición inicial en la barra
							plantas[ite].seleccionada=false;								// Deselecciona la planta
						}
						else {														// Si el mouse no está en la barra superior
							int indiceX = cua.cercanoLibre(entorno.mouseX(), entorno.mouseY()).x;		// Obtiene el índice más cercano en X que esté libre
							int indiceY = cua.cercanoLibre(entorno.mouseX(), entorno.mouseY()).y;		// Obtiene el índice más cercano en Y que esté libre
							if(cua.ocupado[indiceX][indiceY]) {						// Si la casilla está ocupada
								return;												// No hace nada
							}

							if (!plantas[ite].plantada) {								// Si la planta no estaba plantada
								this.ticksProximaPlanta = this.tiempoJuego + this.cooldownPlanta;	// Actualiza el cooldown de la planta solo la primera vez que se planta
							}
							
							plantas[ite].arrastrar(cua.corX[indiceX],cua.corY[indiceY]);		// Mueve la planta a la casilla más cercana
							cua.ocupado[indiceX][indiceY] = true;								// Marca la casilla como ocupada
							plantas[ite].plantada = true;											// Marca la planta como plantada
							//this.ticksProximaPlanta = this.tiempoJuego + this.cooldownPlanta;		// actualizaba el cooldown de la planta cada vez que se plantaba
						}
					}
				}
			}
			
			for(int ite=0; ite < this.nueces.length;ite++) {					// Recorre las nueces
				if (nueces[ite] != null) {											// Si la nuez existe y
					if(nueces[ite].seleccionada) {										// Si la nuez está seleccionada y
						if(entorno.mouseY() < 70 && !nueces[ite].plantada ) {				// Si el mouse está en la barra superior y la nuez no está plantada
							nueces[ite].arrastrar(150, 50);							// Vuelve la nuez a su posición inicial
						}
						else {														// Si no está en la barra superior
							int indiceX = cua.cercanoLibre(entorno.mouseX(), entorno.mouseY()).x;		// Obtiene el índice más cercano en X
							int indiceY = cua.cercanoLibre(entorno.mouseX(), entorno.mouseY()).y;		// Obtiene el índice más cercano en Y
							if(cua.ocupado[indiceX][indiceY]) {						// Si la casilla está ocupada
								return;												// No hace nada
							}

							if (!nueces[ite].plantada) {								// Si la nuez no estaba plantada
								this.ticksProximaNuez = this.tiempoJuego + this.cooldownNuez;	// Actualiza el cooldown de la nuez solo la primera vez que se planta
							}

							nueces[ite].arrastrar(cua.corX[indiceX],cua.corY[indiceY]);		// Mueve la nuez a la casilla más cercana
							cua.ocupado[indiceX][indiceY] = true;								// Marca la casilla como ocupada
							nueces[ite].plantada = true;				// Marca la nuez como plantada
							//this.ticksProximaNuez = this.tiempoJuego + this.cooldownNuez;		// actualizaba el cooldown de la nuez cada vez que se plantaba
						}
					}
				}
			}
			for(int ite=0; ite < this.papas.length;ite++) {					// Recorre las papas
				if (papas[ite] != null) {											// Si la papa existe y
					if(papas[ite].seleccionada) {										// Si la papa está seleccionada y
						if(entorno.mouseY() < 70 && !papas[ite].plantada ) {				// Si el mouse está en la barra superior y la papa no está plantada
							papas[ite].arrastrar(250, 50);							// Vuelve la papa a su posición inicial
						}
						else {														// Si no está en la barra superior
							int indiceX = cua.cercanoLibre(entorno.mouseX(), entorno.mouseY()).x;		// Obtiene el índice más cercano en X
							int indiceY = cua.cercanoLibre(entorno.mouseX(), entorno.mouseY()).y;		// Obtiene el índice más cercano en Y
							if(cua.ocupado[indiceX][indiceY]) {						// Si la casilla está ocupada
								return;												// No hace nada
							}

							if (!papas[ite].plantada) {								// Si la papa no estaba plantada
								this.ticksProximaPapa = this.tiempoJuego + this.cooldownPapa;	// Actualiza el cooldown de la papa solo la primera vez que se planta
							}

							papas[ite].arrastrar(cua.corX[indiceX],cua.corY[indiceY]);		// Mueve la papa a la casilla más cercana
							cua.ocupado[indiceX][indiceY] = true;								// Marca la casilla como ocupada
							papas[ite].plantada = true;				// Marca la papa como plantada
							//this.ticksProximaPapa = this.tiempoJuego + this.cooldownPapa;		// actualizaba el cooldown de la papa cada vez que se plantaba
						}
					}
				}
			}
		}
		
		// Reviso colisiones entre proyectiles y zombies
		for (int p = 0; p < proyectiles.length; p++) {			// Reviso cada proyectil
		    if (proyectiles[p] != null) {						// Si el proyectil existe
		        for (int z = 0; z < zombies.length; z++) {			// Reviso cada zombie
		            if (zombies[z] != null) {						// Si el zombie existe y
		                // Radio de colision
		                if (distancia(proyectiles[p].getX(), proyectiles[p].getY(), zombies[z].x, zombies[z].y) < 20) {	// Si el proyectil colisiona con el zombie
		                    proyectiles[p] = null;																			// Elimina el proyectil
		                    zombies[z].vida--; 																				// El zombie recibe daño

		                    if (zombies[z].vida <= 0) {					// Si la vida del zombie es menor o igual a 0
		                        zombies[z] = null; 							// El zombie muere
		                        this.enemigosEliminados++;					// Incrementa el contador de enemigos eliminados
		                    }
		                    break;	// Sale del ciclo de zombies
		                }
		            }
		        }
		    }
		}

		// Movimiento de plantas con las flechas del teclado						
		for(int ite=0; ite < plantas.length;ite++) {			// Recorre las plantas
			if(plantas[ite] != null) {							// Si la planta existe y
				if(entorno.sePresiono(entorno.TECLA_ARRIBA)){		// Si se presionó la flecha arriba
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada) {	// Si la planta está seleccionada y plantada
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;	// Obtiene el índice X de la planta
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;	// Obtiene el índice Y de la planta
						if(indiceY >= 1 && !this.cua.ocupado[indiceX][indiceY-1]) {		// Si no está en la fila superior y la casilla de arriba no está ocupada
							this.cua.ocupado[indiceX][indiceY] = false;						// Marca la casilla actual como desocupada
							this.cua.ocupado[indiceX][indiceY-1] = true;					// Marca la casilla de arriba como ocupada
							this.plantas[ite].y -= 100 ;									// Mueve la planta hacia arriba
						}
					}
				}


				// Mover ABAJO						
				if(entorno.sePresiono(entorno.TECLA_ABAJO)){		// Si se presionó la flecha abajo
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada ) {		// Si la planta está seleccionada y plantada
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;			// Obtiene el índice X de la planta
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;			// Obtiene el índice Y de la planta
						if(indiceY <= 3 && !this.cua.ocupado[indiceX][indiceY+1]) {				// Si no está en la fila inferior y la casilla de abajo no está ocupada
							this.cua.ocupado[indiceX][indiceY] = false;								// Marca la casilla actual como desocupada
							this.cua.ocupado[indiceX][indiceY+1] = true;							// Marca la casilla de abajo como ocupada
							this.plantas[ite].y += 100 ;											// Mueve la planta hacia abajo
						}
					}	
				}


				// Mover DERECHA						
				if(entorno.sePresiono(entorno.TECLA_DERECHA)) {		// Si se presionó la flecha derecha
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada) {		// Si la planta está seleccionada y plantada
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;			// Obtiene el índice X de la planta
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;			// Obtiene el índice Y de la planta
						if(indiceX <= 6 && !this.cua.ocupado[indiceX+1][indiceY]) {				// Si no está en la columna derecha y la casilla de la derecha no está ocupada
							this.cua.ocupado[indiceX][indiceY] = false;								// Marca la casilla actual como desocupada
							this.cua.ocupado[indiceX+1][indiceY] = true;							// Marca la casilla de la derecha como ocupada
							this.plantas[ite].x += 100 ;											// Mueve la planta hacia la derecha
						}

					}
				}


				// Mover IZQUIERDA						
				if(entorno.sePresiono(entorno.TECLA_IZQUIERDA)) {	// Si se presionó la flecha izquierda
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada) {		// Si la planta está seleccionada y plantada
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;			// Obtiene el índice X de la planta
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;			// Obtiene el índice Y de la planta
						if(indiceX > 1 && !this.cua.ocupado[indiceX-1][indiceY]) {				// Si no está en la columna izquierda y la casilla de la izquierda no está ocupada
							this.cua.ocupado[indiceX][indiceY] = false;								// Marca la casilla actual como desocupada
							this.cua.ocupado[indiceX-1][indiceY] = true;							// Marca la casilla de la izquierda como ocupada
							this.plantas[ite].x -= 100 ;											// Mueve la planta hacia la izquierda

						}
					}	
				}
			}
		}
		
		// Movimiento de nueces con las flechas del teclado						
		for(int ite=0; ite < nueces.length;ite++) {			// Recorre las nueces
					if(nueces[ite] != null) {							// Si la nuez existe y
						if(entorno.sePresiono(entorno.TECLA_ARRIBA) || entorno.sePresiono('w')){		// Si se presionó la flecha arriba o 'w'
							if(this.nueces[ite].seleccionada && this.nueces[ite].plantada) {	// Si la nuez está seleccionada y plantada
								int indiceX = cua.cercano(nueces[ite].x, nueces[ite].y).x;	// Obtiene el índice X de la nuez
								int indiceY = cua.cercano(nueces[ite].x, nueces[ite].y).y;	// Obtiene el índice Y de la nuez
								if(indiceY >= 1 && !this.cua.ocupado[indiceX][indiceY-1]) {		// Si no está en la fila superior y la casilla de arriba no está ocupada
									this.cua.ocupado[indiceX][indiceY] = false;						// Marca la casilla actual como desocupada
									this.cua.ocupado[indiceX][indiceY-1] = true;					// Marca la casilla de arriba como ocupada
									this.nueces[ite].y -= 100 ;									// Mueve la nuez hacia arriba
								}
							}
						}


						// Mover ABAJO						
						if(entorno.sePresiono(entorno.TECLA_ABAJO) || entorno.sePresiono('s')){		// Si se presionó la flecha abajo o 's'
							if(this.nueces[ite].seleccionada && this.nueces[ite].plantada ) {		// Si la nuez está seleccionada y plantada
								int indiceX = cua.cercano(nueces[ite].x, nueces[ite].y).x;			// Obtiene el índice X de la nuez
								int indiceY = cua.cercano(nueces[ite].x, nueces[ite].y).y;			// Obtiene el índice Y de la nuez
								if(indiceY <= 3 && !this.cua.ocupado[indiceX][indiceY+1]) {				// Si no está en la fila inferior y la casilla de abajo no está ocupada
									this.cua.ocupado[indiceX][indiceY] = false;								// Marca la casilla actual como desocupada
									this.cua.ocupado[indiceX][indiceY+1] = true;							// Marca la casilla de abajo como ocupada
									this.nueces[ite].y += 100 ;											// Mueve la nuez hacia abajo
								}
							}	
						}


						// Mover DERECHA						
						if(entorno.sePresiono(entorno.TECLA_DERECHA) || entorno.sePresiono('d')) {		// Si se presionó la flecha derecha o 'd'
							if(this.nueces[ite].seleccionada && this.nueces[ite].plantada) {		// Si la nuez está seleccionada y plantada
								int indiceX = cua.cercano(nueces[ite].x, nueces[ite].y).x;			// Obtiene el índice X de la nuez
								int indiceY = cua.cercano(nueces[ite].x, nueces[ite].y).y;			// Obtiene el índice Y de la nuez
								if(indiceX <= 6 && !this.cua.ocupado[indiceX+1][indiceY]) {				// Si no está en la columna derecha y la casilla de la derecha no está ocupada
									this.cua.ocupado[indiceX][indiceY] = false;								// Marca la casilla actual como desocupada
									this.cua.ocupado[indiceX+1][indiceY] = true;							// Marca la casilla de la derecha como ocupada
									this.nueces[ite].x += 100 ;											// Mueve la nuez hacia la derecha
								}

							}
						}


						// Mover IZQUIERDA						
						if(entorno.sePresiono(entorno.TECLA_IZQUIERDA) || entorno.sePresiono('a')) {	// Si se presionó la flecha izquierda o 'a'
							if(this.nueces[ite].seleccionada && this.nueces[ite].plantada) {		// Si la nuez está seleccionada y plantada
								int indiceX = cua.cercano(nueces[ite].x, nueces[ite].y).x;			// Obtiene el índice X de la nuez
								int indiceY = cua.cercano(nueces[ite].x, nueces[ite].y).y;			// Obtiene el índice Y de la nuez
								if(indiceX > 1 && !this.cua.ocupado[indiceX-1][indiceY]) {				// Si no está en la columna izquierda y la casilla de la izquierda no está ocupada
									this.cua.ocupado[indiceX][indiceY] = false;								// Marca la casilla actual como desocupada
									this.cua.ocupado[indiceX-1][indiceY] = true;							// Marca la casilla de la izquierda como ocupada
									this.nueces[ite].x -= 100 ;											// Mueve la nuez hacia la izquierda

								}
							}	
						}
					}
				}
		
		// Mueve y dibuja los zombies				
		for (int i = 0; i < this.zombies.length; i++) {			// Recorre los zombies
			if (this.zombies[i] != null) {						// Si el zombie existe
				this.zombies[i].mover();							// Mueve el zombie
				this.zombies[i].dibujar();							// Dibuja el zombie
				
				if (this.zombies[i].x < 0) {						// Si el zombie sale de la pantalla
					this.zombies[i] = null;								// Elimina el zombie
				}
			}
		}
		

		// Dibujar y actualizar explosiones activas
		for (int i = 0; i < explosiones.length; i++) {
			if (explosiones[i] != null) {
				explosiones[i].dibujar();
				if (explosiones[i].termino()) {
					explosiones[i] = null;
				}
			}
		}


		// Crear nuevos zombies
		// Si todavia quedan enemigos por crear y se da la probabilidad
		if (this.enemigosRestantesPorCrear > 0 && Math.random() < 0.009) {	
			crearZombie(); // Llama al metodo para crear un zombie
		}

		// Crear nuevas plantas si no hay plantas sin plantar (en la barra)
		if(!plantasNoPlantadas(this.plantas) && this.tiempoJuego >= this.ticksProximaPlanta) {	// Si no hay plantas sin plantar y se cumplió el cooldown
			crearPlanta(this.plantas); // Llama al metodo para crear una planta
		}
		// Crear nuevas nueces si no hay nueces sin plantar (en la barra)
		if(!nuecesNoPlantadas(this.nueces) && this.tiempoJuego >= this.ticksProximaNuez) {	// Si no hay nueces sin plantar y se cumplió el cooldown
				crearNuez(this.nueces); // Llama al metodo para crear una nuez
			}
		// Crear nuevas papas si no hay papas sin plantar (en la barra)
		if(!papasNoPlantadas(this.papas) && this.tiempoJuego >= this.ticksProximaPapa) {	// Si no hay papas sin plantar y se cumplió el cooldown
				crearPapa(this.papas); // Llama al metodo para crear una papa
			}
		
		// Chequeos de fin de juego
		chequearDerrota();
		chequearVictoria();
	
	} // fin del metodo tick()


	// Verifica si hay plantas sin plantar (en la barra superior)
	public boolean plantasNoPlantadas(Planta[] pl) {
		for(Planta p:pl) {
			if(p != null && !p.plantada) { // Si la planta existe y no esta plantada
				return true; // Hay plantas esperando
			}
		}
		return false;
	}
	// Verifica si hay nueces no plantadas (en la barra superior)
	public boolean nuecesNoPlantadas(Nuez[] nu) {
		for(Nuez n:nu) {
			if(n != null && !n.plantada) { // Si la nuez existe y no esta plantada
				return true; // Hay nueces esperando
			}
		}
		return false;
	}
	// Verifica si hay papas no plantadas (en la barra superior)
	public boolean papasNoPlantadas(Papa[] pa) {
		for(Papa papa: pa) {
			if(papa != null && !papa.plantada) { // Si la papa existe y no esta plantada
				return true; // Hay papas esperando
			}
		}
		return false;
	}
	
	// Crea una nueva planta en el arreglo de plantas
	private void crearPlanta(Planta[] pl) {				// Crea una nueva planta en el arreglo de plantas
		for(int x=0; x < pl.length;x++) {				// Recorre el arreglo de plantas
			if(pl[x] == null) {								// Si hay un espacio vacío
				pl[x] = new Planta(50,50,entorno);		// Crea una nueva planta en la posición inicial
				return;
			}
		}
	}
	private void crearNuez(Nuez[] nu) {				// Crea una nueva nuez en el arreglo de nueces
		for(int x=0; x < nu.length;x++) {				// Recorre el arreglo de nueces
			if(nu[x] == null) {								// Si hay un espacio vacío
				nu[x] = new Nuez(150,50,entorno);		// Crea una nueva nuez en la posición inicial
				return;
			}
		}
	}
	private void crearPapa(Papa[] ex) {				// Crea una nueva explosiva en el arreglo de explosivas
		for(int x=0; x < ex.length;x++) {				// Recorre el arreglo de explosivas
			if(ex[x] == null) {								// Si hay un espacio vacío
				ex[x] = new Papa(250,50,entorno);		// Crea una nueva explosiva en la posición inicial
				return;
			}
		}
	}
	
	// Crea un nuevo zombie en el arreglo de zombies
	private void crearZombie() {				// Crea un nuevo zombie en el arreglo de zombies
		for (int i = 0; i < this.zombies.length; i++) {				// Recorre el arreglo de zombies
			if (this.zombies[i] == null) {							// Si hay un espacio vacío
				double x = entorno.ancho() + 50;							// Posición inicial del zombie (fuera de la pantalla)
				int filaAleatoria = (int)(Math.random() * 5);				// Selecciona una fila aleatoria
				double y = this.cua.corY[filaAleatoria];					// Posición Y basada en la fila seleccionada
				int vida = 2;												// Vida del zombie
				this.zombies[i] = new Zombie(x, y, vida, this.entorno);		// Crea el nuevo zombie
				this.enemigosRestantesPorCrear--;							// Disminuye la cantidad de enemigos restantes por crear
				return;
				}
			}
	
		// Revisa colisiones entre zombies y plantas (eliminar plantas)
		for (int z = 0; z < zombies.length; z++) {					// Recorre cada zombie
		    if (zombies[z] != null) {									// Si el zombie existe
		        for (int pl = 0; pl < plantas.length; pl++) {				// Revisa cada planta
		            if (plantas[pl] != null && plantas[pl].plantada) {			// Si la planta existe y está plantada
		                if (distancia(zombies[z].x, zombies[z].y, plantas[pl].x, plantas[pl].y) < 25) {	// Si el zombie está en contacto con la planta
		                    int indiceX = cua.cercano(plantas[pl].x, plantas[pl].y).x;					// Obtiene el índice X de la planta
		                    int indiceY = cua.cercano(plantas[pl].x, plantas[pl].y).y;					// Obtiene el índice Y de la planta
		                    cua.ocupado[indiceX][indiceY] = false; 										// Marca la casilla como desocupada
		                    plantas[pl] = null;															// Elimina la planta
		                }
		            }
		        }
		    }
		}
	}
	
	// Verifica si hay un zombie en la misma fila que la planta
	private boolean hayZombieEnFila(Planta p) {
		int filaPlanta = cua.cercano(p.x, p.y).y;				//Fila de la planta
		for(Zombie z:this.zombies) {							//Reviso todos los zombies
			if(z != null) {										//Si el zombie está en la misma fila que la planta
				int filaZombie = cua.cercano(z.x, z.y).y;			//Fila del zombie
				if(filaZombie == filaPlanta && z.x > p.x) {			//Si el zombie está en la misma fila y adelante de la planta
					return true;										//Hay un zombie en la fila
				}

			}
		}
		return false; // No hay plantas esperando
	}

	private void eliminarZombiesAlrededor(int x, int y, int rango) {	// Elimina los zombies dentro del rango especificado alrededor de la posición (x, y)
    for (int z = 0; z < zombies.length; z++) {
        if (zombies[z] == null) continue;

        // casilla del zombie
        int zx = cua.cercano(zombies[z].x, zombies[z].y).x;				
        int zy = cua.cercano(zombies[z].x, zombies[z].y).y;

		// Si el zombie está dentro del rango
        if (Math.abs(zx - x) <= rango && Math.abs(zy - y) <= rango) {	// Si el zombie está dentro del rango (posiciones de casillas con diferencia de una casilla tanto en X como en Y)
            zombies[z] = null;						// Elimina el zombie
            this.enemigosEliminados++;				// Incrementa el contador de enemigos eliminados
        }
    }
}

	@SuppressWarnings("unused") // Suprime warnings (avisos) de codigo no usado


	public static void main(String[] args) {
		Juego juego = new Juego();					// Crea el juego
	}

	// Verifica si el jugador perdió
	private void chequearDerrota() {				// Verifica si el jugador perdió
		for (int z = 0; z < zombies.length; z++) {		
		    if (zombies[z] != null) {					// Si el zombie existe
		        if (zombies[z].x < 60) {					// Si el zombie llega a los regalos
		            this.estadoJuego = perdido;				// El jugador perdió
		            return; 								
				}
			}
		}
	}
	// Verifica si el jugador ganó
	private void chequearVictoria() {				// Verifica si el jugador ganó
		if (this.enemigosEliminados >= this.totalEnemigos) {	// Si se eliminaron todos los enemigos
			this.estadoJuego = ganado;							// El jugador ganó
		}
	}
}	// fin de la clase Juego