# 🌻 Plants vs. Zombies — Java Edition

Implementación en **Java** del clásico videojuego de estrategia *Tower Defense*, desarrollado aplicando principios de Programación Orientada a Objetos, manejo de grillas dinámicas y sincronización de eventos en tiempo real.

## 🚀 Características Principales
* **Gestión de Grilla y Tablero:** Modelado matricial (`Tablero`, `Casillero`) para el posicionamiento estratégico de defensas y el desplazamiento continuo de oleadas de enemigos.
* **Polimorfismo de Entidades:** Jerarquía de clases para distintos tipos de unidades defensivas (`Planta`, `Girasol`, `Lanzaguisantes`, `Nuez`) y enemigos (`Zombie`, `ZombieComun`, `ZombieCono`) con atributos y comportamientos propios.
* **Detección de Colisiones y Proyectiles:** Control en tiempo real de disparos (`Proyectil`), cálculo de impacto por fila, reducción de puntos de vida y limpieza de entidades en memoria.
* **Economía y Ciclo de Juego:** Sistema de generación y recolección de recursos (`Sol`), temporizadores de aparición de oleadas y evaluación automática de condiciones de victoria/derrota.

## 🛠️ Tecnologías y Conceptos Aplicados
* **Lenguaje:** Java (JDK)
* **Paradigma:** Programación Orientada a Objetos (Herencia, Polimorfismo, Clases Abstractas, Encapsulamiento y Colecciones).
* **Librerías Gráficas y Entorno:** Java AWT / Swing y Eclipse IDE.
* **Control de Versiones:** Git & GitHub.

## 📐 Arquitectura y Vista del Proyecto
El diseño del sistema desacopla el motor de renderizado de la lógica de comportamiento de plantas, proyectiles y enemigos dentro de la carpeta `/src`:

![Vista del Juego](docs/captura-pvz.png)
*(Nota: Si sacás una captura del juego corriendo y la subís a una carpeta `docs/` con el nombre `captura-pvz.png`, se va a mostrar acá igual que tu diagrama en el proyecto de plantas).*

## ⚙️ Cómo ejecutarlo
1. Clonar el repositorio:
   ```bash
   git clone [https://github.com/Lucaelcapo876/juego-pvz.git](https://github.com/Lucaelcapo876/juego-pvz.git)
