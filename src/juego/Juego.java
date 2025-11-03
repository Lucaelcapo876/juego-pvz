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
<<<<<<< HEAD
	Nuez[] nueces;
	BarraSup estadoHud; // Barra de estado superior
=======
	BarraSup estadoHud;
	int estadoJuego; 
	int JUGANDO = 0;
	int GANADO = 1;
	int PERDIDO = 2;
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
	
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
<<<<<<< HEAD
		nueces = new Nuez[15];
		nueces[0] = new Nuez(100, 50, entorno); // Crea la primera nuez (en la barra)
		
		// Inicializa la barra de estado
		this.estadoHud = new BarraSup(this.entorno);
		
		// Valores iniciales del juego
		this.estadoJuego = jugando;
		this.totalEnemigos = 50;
=======

		this.estadoHud = new BarraSup(this.entorno);
		
		this.estadoJuego = JUGANDO;
		this.totalEnemigos = 10;
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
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

<<<<<<< HEAD
	public double distancia(double x1, double y1, double x2, double y2) {
=======
	// Método para calcular la distancia entre dos puntos
	private double distancia(double x1, double y1, double x2, double y2) {
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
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
<<<<<<< HEAD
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
=======
		if (this.estadoJuego == GANADO) {												// Juego terminado - victoria
			cua.dibujarPantallaVictoria(this.tiempoJuego, this.enemigosEliminados);		// Mostrar pantalla de victoria
			return;
		}
		
		if (this.estadoJuego == PERDIDO) {												// Juego terminado - derrota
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
		
		this.estadoHud.dibujar(this.tiempoJuego, this.enemigosEliminados);	// Dibuja la barra superior
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
		

		// Dibuja las plantas y maneja sus disparos
		for(int ite=0;ite < plantas.length;ite ++ ) {
			if(plantas[ite] != null) { // Si la planta existe
				plantas[ite].dibujar(); // La dibuja
				
<<<<<<< HEAD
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
=======
				// Llama al método tickDisparo() de la planta
				Proyectil nuevoProyectil = null;	// Inicializa el nuevo proyectil
				if (plantas[ite].plantada && hayZombieEnFila(plantas[ite])) {	//si la planta está plantada y hay un zombie en su fila
					nuevoProyectil = plantas[ite].tickDisparo();	// Llama al método tickDisparo() de la planta
				}
				
				if (nuevoProyectil != null) {								// Si la planta disparó, agrega el proyectil al arreglo
			        for (int p = 0; p < proyectiles.length; p++) {			// Encuentra un espacio vacío en el arreglo de proyectiles
			            if (proyectiles[p] == null) {						// Si encuentra un espacio vacío
			                proyectiles[p] = nuevoProyectil;				// Agrega el nuevo proyectil
			                break;
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
			            }
			        }
			    }
			}
		}
		
		// Mueve y dibuja los proyectiles
<<<<<<< HEAD
		for (int p = 0; p < proyectiles.length; p++) {
		    if (proyectiles[p] != null) { // Si el proyectil existe
		        proyectiles[p].mover(); // Lo mueve
		        proyectiles[p].dibujar(entorno); // Lo dibuja

				// Si el proyectil sale de la pantalla, lo elimina
		        if (proyectiles[p].getX() > entorno.ancho()) {
		            proyectiles[p] = null;
=======
		for (int p = 0; p < proyectiles.length; p++) {				// Mueve y dibuja los proyectiles
		    if (proyectiles[p] != null) {							// Si el proyectil existe
		        proyectiles[p].mover();								// Mueve el proyectil
		        proyectiles[p].dibujar(entorno);					// Dibuja el proyectil

		        if (proyectiles[p].getX() > entorno.ancho()) {		// Si el proyectil sale de la pantalla, lo elimina
		            proyectiles[p] = null;							// Elimina el proyectil
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
		        }
		    }
		}

<<<<<<< HEAD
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
=======
		// Revisa colisiones entre zombies y plantas
		for (int z = 0; z < zombies.length; z++) {					// Revisa cada zombie
		    if (zombies[z] != null) {								// Si el zombie existe
		        for (int pl = 0; pl < plantas.length; pl++) {			// Revisa cada planta	
		            if (plantas[pl] != null && plantas[pl].plantada) {		// Si la planta existe y está plantada
		                if (distancia(zombies[z].x, zombies[z].y, plantas[pl].x, plantas[pl].y) < 25) {		// Si el zombie está en contacto con la planta
		                    int indiceX = cua.cercano(plantas[pl].x, plantas[pl].y).x;						// Obtiene el índice X de la planta
		                    int indiceY = cua.cercano(plantas[pl].x, plantas[pl].y).y;						// Obtiene el índice Y de la planta
		                    cua.ocupado[indiceX][indiceY] = false; 											// Marca la celda como desocupada
		                    plantas[pl] = null;																// Elimina la planta
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
		                }
		            }
		        }
		    }
		}
		

<<<<<<< HEAD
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
=======
		// Reviso si se presionó el botón izquierdo del mouse
		if(entorno.sePresionoBoton(entorno.BOTON_IZQUIERDO)) {				// Si se presionó el botón izquierdo del mouse
			for(int ite=0; ite < plantas.length; ite ++) {						// Recorre las plantas
				if(plantas[ite] != null) {										// Si la planta existe y
					if(plantas[ite].encima(entorno.mouseX(),entorno.mouseY())){		// Si el mouse está encima de la planta
						plantas[ite].seleccionada=true;									// Selecciona la planta
					}
					else {															// Si no está encima
						plantas[ite].seleccionada=false;								// Deselecciona la planta
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
					}
				}
			}
		}

<<<<<<< HEAD
		// Reviso si se esta presionando el boton izquierdo (para arrastrar)
		if(entorno.estaPresionado(entorno.BOTON_IZQUIERDO)) {
			for(int ite=0; ite < plantas.length;ite++) {
				if(plantas[ite] != null && plantas[ite].seleccionada) { // Si la planta existe y esta seleccionada
					int indiceX = cua.cercano(entorno.mouseX(), entorno.mouseY()).x;
					int indiceY = cua.cercano(entorno.mouseX(), entorno.mouseY()).y;
					plantas[ite].arrastrar(entorno.mouseX(), entorno.mouseY()); // La planta sigue al mouse
					
					if(plantas[ite].plantada) // Si la planta ya estaba plantada
						cua.ocupado[indiceX][indiceY] = false; // Desocupa la celda vieja (mientras arrastra)
=======
		// Reviso si se está presionando el botón izquierdo del mouse
		if(entorno.estaPresionado(entorno.BOTON_IZQUIERDO)) {				// Si se está presionando el botón izquierdo del mouse
			for(int ite=0; ite < plantas.length;ite++) {						// Recorre las plantas
				if(plantas[ite] != null && plantas[ite].seleccionada) {				// Si la planta existe y está seleccionada
					int indiceX = cua.cercano(entorno.mouseX(), entorno.mouseY()).x;	// Obtiene el índice más cercano en X
					int indiceY = cua.cercano(entorno.mouseX(), entorno.mouseY()).y;	// Obtiene el índice más cercano en Y
					plantas[ite].arrastrar(entorno.mouseX(), entorno.mouseY());			// Marca la celda anterior como desocupada si la planta ya estaba plantada
					if(plantas[ite].plantada) 										// Si la planta ya estaba plantada
						cua.ocupado[indiceX][indiceY] = false;						// Marca la celda anterior como desocupada
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
				}
			}
		}

<<<<<<< HEAD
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
=======
		// Reviso si se levantó el botón izquierdo del mouse
		if(entorno.seLevantoBoton(entorno.BOTON_IZQUIERDO)) {				// Si se levantó el botón izquierdo del mouse
			for(int ite=0; ite < this.plantas.length;ite++) {					// Recorre las plantas
				if (plantas[ite] != null) {											// Si la planta existe y
					if(plantas[ite].seleccionada) {										// Si la planta está seleccionada y
						if(entorno.mouseY() < 70 && !plantas[ite].plantada ) {				// Si el mouse está en la barra superior y la planta no está plantada
							plantas[ite].arrastrar(50, 50);							// Vuelve la planta a su posición inicial
						}
						else {														// Si no está en la barra superior
							int indiceX = cua.cercanoL(entorno.mouseX(), entorno.mouseY()).x;		// Obtiene el índice más cercano en X
							int indiceY = cua.cercanoL(entorno.mouseX(), entorno.mouseY()).y;		// Obtiene el índice más cercano en Y
							if(cua.ocupado[indiceX][indiceY]) {						// Si la celda está ocupada
								return;												// No hace nada
							}
							plantas[ite].arrastrar(cua.corX[indiceX],cua.corY[indiceY]);		// Mueve la planta a la celda más cercana
							cua.ocupado[indiceX][indiceY] = true;								// Marca la celda como ocupada
							plantas[ite].plantada = true;										// Marca la planta como plantada
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
						}
					}
				}
			}
		}
		
		// Reviso colisiones entre proyectiles y zombies
<<<<<<< HEAD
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
=======
		for (int p = 0; p < proyectiles.length; p++) {			// Reviso cada proyectil
		    if (proyectiles[p] != null) {						// Si el proyectil existe
		        for (int z = 0; z < zombies.length; z++) {			// Reviso cada zombie
		            if (zombies[z] != null) {						// Si el zombie existe y
		                // Radio de colision
		                if (distancia(proyectiles[p].getX(), proyectiles[p].getY(), zombies[z].x, zombies[z].y) < 20) {	// Si el proyectil colisiona con el zombie
		                    proyectiles[p] = null;																			// Elimina el proyectil
		                    zombies[z].vida--; 																				// El zombie recibe daño

		                    if (zombies[z].vida <= 0) {											// Si la vida del zombie es menor o igual a 0
		                        zombies[z] = null; 													// El zombie muere
		                        this.enemigosEliminados++;											// Incrementa el contador de enemigos eliminados
		                    }
		                    break;	// Sale del ciclo de zombies
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
		                }
		            }
		        }
		    }
		}

		// Movimiento de plantas con las flechas del teclado
<<<<<<< HEAD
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
=======
		for(int ite=0; ite < plantas.length;ite++) {			// Recorre las plantas
			if(plantas[ite] != null) {							// Si la planta existe y
				if(entorno.sePresiono(entorno.TECLA_ARRIBA)){		// Si se presionó la flecha arriba
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada) {	// Si la planta está seleccionada y plantada
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;	// Obtiene el índice X de la planta
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;	// Obtiene el índice Y de la planta
						if(indiceY >= 1 && !this.cua.ocupado[indiceX][indiceY-1]) {		// Si no está en la fila superior y la celda de arriba no está ocupada
							this.cua.ocupado[indiceX][indiceY] = false;						// Marca la celda actual como desocupada
							this.cua.ocupado[indiceX][indiceY-1] = true;					// Marca la celda de arriba como ocupada
							this.plantas[ite].y -= 100 ;									// Mueve la planta hacia arriba
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
						}
					}
				}

<<<<<<< HEAD
				// Mover ABAJO
				if(entorno.sePresiono(entorno.TECLA_ABAJO)){
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada ) {
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;
						if(indiceY <= 3 && !this.cua.ocupado[indiceX][indiceY+1]) {
							this.cua.ocupado[indiceX][indiceY] = false;				
							this.cua.ocupado[indiceX][indiceY+1] = true;
							this.plantas[ite].y += 100 ;
=======
				if(entorno.sePresiono(entorno.TECLA_ABAJO)){		// Si se presionó la flecha abajo
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada ) {		// Si la planta está seleccionada y plantada
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;			// Obtiene el índice X de la planta
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;			// Obtiene el índice Y de la planta
						if(indiceY <= 3 && !this.cua.ocupado[indiceX][indiceY+1]) {				// Si no está en la fila inferior y la celda de abajo no está ocupada
							this.cua.ocupado[indiceX][indiceY] = false;								// Marca la celda actual como desocupada
							this.cua.ocupado[indiceX][indiceY+1] = true;							// Marca la celda de abajo como ocupada
							this.plantas[ite].y += 100 ;											// Mueve la planta hacia abajo
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
						}
					}	
				}

<<<<<<< HEAD
				// Mover DERECHA
				if(entorno.sePresiono(entorno.TECLA_DERECHA)) {
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada) {
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;
						if(indiceX <= 6 && !this.cua.ocupado[indiceX+1][indiceY]) {	
							this.cua.ocupado[indiceX][indiceY] = false;	
							this.cua.ocupado[indiceX+1][indiceY] = true;
							this.plantas[ite].x += 100 ;
=======
				if(entorno.sePresiono(entorno.TECLA_DERECHA)) {		// Si se presionó la flecha derecha
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada) {		// Si la planta está seleccionada y plantada
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;			// Obtiene el índice X de la planta
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;			// Obtiene el índice Y de la planta
						if(indiceX <= 6 && !this.cua.ocupado[indiceX+1][indiceY]) {				// Si no está en la columna derecha y la celda de la derecha no está ocupada
							this.cua.ocupado[indiceX][indiceY] = false;								// Marca la celda actual como desocupada
							this.cua.ocupado[indiceX+1][indiceY] = true;							// Marca la celda de la derecha como ocupada
							this.plantas[ite].x += 100 ;											// Mueve la planta hacia la derecha
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
						}

					}
				}

<<<<<<< HEAD
				// Mover IZQUIERDA
				if(entorno.sePresiono(entorno.TECLA_IZQUIERDA)) {
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada) {
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;	
						if(indiceX > 1 && !this.cua.ocupado[indiceX-1][indiceY]) {
							this.cua.ocupado[indiceX][indiceY] = false;	
							this.cua.ocupado[indiceX-1][indiceY] = true;
							this.plantas[ite].x -= 100 ;
=======
				if(entorno.sePresiono(entorno.TECLA_IZQUIERDA)) {	// Si se presionó la flecha izquierda
					if(this.plantas[ite].seleccionada && this.plantas[ite].plantada) {		// Si la planta está seleccionada y plantada
						int indiceX = cua.cercano(plantas[ite].x, plantas[ite].y).x;			// Obtiene el índice X de la planta
						int indiceY = cua.cercano(plantas[ite].x, plantas[ite].y).y;			// Obtiene el índice Y de la planta
						if(indiceX > 1 && !this.cua.ocupado[indiceX-1][indiceY]) {				// Si no está en la columna izquierda y la celda de la izquierda no está ocupada
							this.cua.ocupado[indiceX][indiceY] = false;								// Marca la celda actual como desocupada
							this.cua.ocupado[indiceX-1][indiceY] = true;							// Marca la celda de la izquierda como ocupada
							this.plantas[ite].x -= 100 ;											// Mueve la planta hacia la izquierda
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
						}
					}	
				}
			}
		}
		
		// Mueve y dibuja los zombies
<<<<<<< HEAD
		for (int i = 0; i < this.zombies.length; i++) {
			if (this.zombies[i] != null) { // Si el zombie existe
				this.zombies[i].mover(); // Lo mueve
				this.zombies[i].dibujar(); // Lo dibuja
				
				if (this.zombies[i].x < 0) { // Si el zombie sale de la pantalla (llego a la casa)
					this.zombies[i] = null; // Lo elimina
=======
		for (int i = 0; i < this.zombies.length; i++) {			// Recorre los zombies
			if (this.zombies[i] != null) {						// Si el zombie existe
				this.zombies[i].mover();							// Mueve el zombie
				this.zombies[i].dibujar();							// Dibuja el zombie
				
				if (this.zombies[i].x < 0) {						// Si el zombie sale de la pantalla
					this.zombies[i] = null;								// Elimina el zombie
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
				}
			}
		}
		
		// Crear nuevos zombies
<<<<<<< HEAD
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
=======
		if (Math.random() < 0.009) {	// Crea un nuevo zombie con cierta probabilidad
			crearZombie();
		}

		// Crear nuevas plantas si no hay plantas no plantadas
		if(!plantasNoPlantadas(this.plantas)) {	// Si no hay plantas no plantadas
			crearPlanta(this.plantas);				// Crea una nueva planta
		}
		
		chequearDerrota();				// Verifica si el jugador perdió
		chequearVictoria();				// Verifica si el jugador ganó
	}


	// Verifica si hay plantas no plantadas
	public boolean plantasNoPlantadas(Planta[] pl) {	// Verifica si hay plantas no plantadas
		for(Planta p:pl) {								// Recorre las plantas
			if(p != null && !p.plantada) {				// Si la planta no está plantada
				return true;								// Retorna true
			}
		}
		return false;									// Retorna false si todas las plantas están plantadas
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
	
	// Verifica si hay un zombie en la misma fila que la planta
	private boolean hayZombieEnFila(Planta p) {
		int filaPlanta = cua.cercano(p.x, p.y).y;				//Fila de la planta
		for(Zombie z:this.zombies) {							//Reviso todos los zombies
			if(z != null) {										//Si el zombie está en la misma fila que la planta
				int filaZombie = cua.cercano(z.x, z.y).y;			//Fila del zombie
				if(filaZombie == filaPlanta && z.x > p.x) {			//Si el zombie está en la misma fila y adelante de la planta
					return true;										//Hay un zombie en la fila
				}
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
			}
		}
		return false; // No hay plantas esperando
	}

<<<<<<< HEAD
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
=======
	@SuppressWarnings("unused")


	public static void main(String[] args) {
		Juego juego = new Juego();					// Crea el juego
	}
	
	private void chequearDerrota() {				// Verifica si el jugador perdió
		for (int z = 0; z < zombies.length; z++) {		// Recorre los zombies
		    if (zombies[z] != null) {					// Si el zombie existe
		        if (zombies[z].x < 60) {					// Si el zombie llega a la casa
		            this.estadoJuego = PERDIDO;				// El jugador perdió
		            return; 								// El juego terminó
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
		        }
		    }
		}
	}
	
<<<<<<< HEAD
	// Verifica si el jugador gano
	private void chequearVictoria() {
		if (this.enemigosEliminados >= this.totalEnemigos) { // Si se eliminaron todos los enemigos
			this.estadoJuego = ganado; // El jugador gano
=======
	private void chequearVictoria() {				// Verifica si el jugador ganó
		if (this.enemigosEliminados >= this.totalEnemigos) {	// Si se eliminaron todos los enemigos
			this.estadoJuego = GANADO;							// El jugador ganó
>>>>>>> 9e309d1c312626b0f7098ed929e7eff42a8ddc13
		}
	}
}