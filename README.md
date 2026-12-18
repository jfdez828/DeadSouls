# Dead Souls

Bienvenido a **Dead Souls**. Este es un videojuego de rol y aventura de texto desarrollado en Java para la consola. El proyecto ha sido diseñado y programado como parte de la entrega de la **Primera Evaluación** para el módulo de Programación de **1.º de DAW (Curso 2026/2027)**.

**Autor:** Jorge Fernández Redondo

## Estructura del Repositorio
El proyecto se encuentra organizado de la siguiente manera:
```text
Deadsouls/
├── .gitignore
├── docs/
│   └── Memoria_JorgeF_v1_2.odt      # Documento de análisis v1.2
├── src/
│   ├── App.java                     # Clase principal: menú, ejecución modularizada y lógica del juego
│   └── util/
│       ├── ColoresANSI.java         # Constantes de colores ANSI y arte ASCII de enemigos
│       └── LectorConsola.java       # Lectura y validación de entradas por consola
└── README.md                        # Documentación actualizada de la versión 1.2
## 📝 Memoria del proyecto

Puedes consultar la documentación detallada del desarrollo en la [Memoria del Proyecto (PDF)](docs/Memoria_JorgeF_v1_2.pdf).



## 📝 Descripción y Objetivo del Juego

En *Dead Souls*, asumes el papel de un valiente aventurero que debe explorar un reino hostil plagado de monstruos. El objetivo principal es **derrotar a 10 enemigos comunes** para limpiar las tierras y hacer aparecer al jefe final: **El Señor de las Sombras**. La partida termina con una victoria absoluta si logras vencer al jefe final, o con una derrota si tus vidas llega a cero en cualquier combate.



## ⚔️ Reglas Básicas del Juego

**Creación de Personaje:** Al iniciar, dispones de 10 puntos de estadística iniciales para repartir libremente entre Vida (+10 PV), Ataque (+2 ATQ) y Defensa (+1 DEF).
**Combate por Turnos:** Durante la exploración, te enfrentarás de forma aleatoria a Duendes, Lobos, Esqueletos u Orcos. Cada turno podrás elegir entre:
*Atacar:* Inflige daño al enemigo basado en tu estadística de ataque (con una ligera variación aleatoria).
*Defenderse:* Duplica tu estadística de defensa durante ese turno para mitigar el daño recibido.
*Usar Objeto:* Permite abrir un inventario rápido para consumir pociones de salud en pleno combate.
**Progresión y Recompensas:** Al derrotar enemigos, conseguirás monedas y puntos de experiencia. Al acumular suficiente experiencia, subirás de nivel, incrementando tus estadísticas máximas de forma permanente.
**La Tienda del Reino:** Podrás gastar tus monedas acumuladas en adquirir pociones de vida o equipamiento pasivo (Dagas afiladas o Escudo reforzado) que mejoran tus atributos de combate de forma permanente.
**Penalización por Derrota:** Si mueres contra un enemigo común, unos aldeanos te rescatarán a cambio de perder la mitad de tus monedas actuales y una de tus tres vidas. Si mueres contra el Boss Final, el contador de enemigos derrotados se reiniciará a 5.
**Derrota final: Dispones de tres vidas de las cuales perderas una cada vez que los aldeanos tengan que rescatarte.La perdida de las tres vidas implica la perdida y finalización de las partida.


## 🛠️ Requisitos Previos

Para poder compilar y ejecutar este videojuego, necesitas tener instalado en tu sistema:

**Java Development Kit (JDK):** Versión 17 o superior.
Una terminal de comandos (CMD, PowerShell, Bash) o un Entorno de Desarrollo Integrado (IDE) como VS Code, IntelliJ IDEA o NetBeans.


## 🚀 Instrucciones para Compilar y Ejecutar



### Opción 1: Desde la Consola de Comandos

Abre tu terminal y navega hasta la carpeta del proyecto donde se encuentra el archivo fuente:
cd ruta/al/proyecto/src

2. Compila el archivo fuente utilizando el compilador de Java (`javac`):

javac Deadsouls.java

3. Ejecuta el programa compilado con la máquina virtual de Java (`java`):

java Deadsouls



### Opción 2: Desde un IDE (VS Code / IntelliJ / NetBeans)

Importa o abre la carpeta raíz del proyecto en tu IDE favorito.
Asegúrate de que el entorno detecta correctamente el SDK de Java configurado.
Busca el archivo `Deadsouls.java` en el explorador de archivos.
Haz clic derecho sobre el archivo y selecciona la opción **Run** (o pulsa el botón de *Play* en la esquina superior derecha).
sigue el mismo estilo de readme pero sin emojis y con lo nuevo que hemos añadido