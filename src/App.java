import java.util.Random;
import java.util.Scanner;
import util.ColoresANSI;
import util.LectorConsola;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Variables de identificación
        String nombreHeroe = "Aventurero";

        // --- SISTEMA DE CREACIÓN DE PERSONAJE (1ª Evaluación) ---
        int vidaMaxima = 80;
        int ataqueHeroe = 10;
        int defensaHeroe = 3;
        int puntosDisponibles = 10;

        System.out.println(ColoresANSI.ANSI_CYAN + "========================================");
        System.out.println("     BIENVENIDO A DEAD SOULS            ");
        System.out.println("========================================" + ColoresANSI.ANSI_RESET);
        System.out.print("Introduce el nombre de tu heroe: ");
        String entradaNombre = scanner.nextLine().trim();

        if (!entradaNombre.isEmpty()) {
            nombreHeroe = entradaNombre;
        } else {
            System.out.println(ColoresANSI.ANSI_YELLOW + "No has introducido ningun nombre. Se usara el predeterminado: " + nombreHeroe + ColoresANSI.ANSI_RESET);
        }

        System.out.println("\nTienes " + ColoresANSI.ANSI_YELLOW + puntosDisponibles + ColoresANSI.ANSI_RESET + " puntos para repartir en tus estadisticas.");
        System.out.println("Estadisticas base -> Vida: " + vidaMaxima + " | Ataque: " + ataqueHeroe + " | Defensa: " + defensaHeroe);

        // Bucle de reparto de puntos de estadísticas
        while (puntosDisponibles > 0) {
            System.out.println("\nTe quedan [" + ColoresANSI.ANSI_YELLOW + puntosDisponibles + ColoresANSI.ANSI_RESET + "] puntos disponibles.");
            System.out.println("1. Aumentar Vida (+10 PV por punto)");
            System.out.println("2. Aumentar Ataque (+2 ATQ por punto)");
            System.out.println("3. Aumentar Defensa (+1 DEF por punto)");

            int eleccionStat = LectorConsola.leerEntero(scanner, "Que estadistica deseas mejorar? (1-3): ");

            if (eleccionStat >= 1 && eleccionStat <= 3) {
                int puntosAAsignar = LectorConsola.leerEntero(scanner, "Cuantos puntos quieres asignarle?: ");

                if (puntosAAsignar > 0 && puntosAAsignar <= puntosDisponibles) {
                    switch (eleccionStat) {
                        case 1:
                            vidaMaxima += (puntosAAsignar * 10);
                            System.out.println(ColoresANSI.ANSI_GREEN + "Vida Maxima aumentada a " + vidaMaxima + "." + ColoresANSI.ANSI_RESET);
                            break;
                        case 2:
                            ataqueHeroe += (puntosAAsignar * 2);
                            System.out.println(ColoresANSI.ANSI_GREEN + "Ataque aumentado a " + ataqueHeroe + "." + ColoresANSI.ANSI_RESET);
                            break;
                        case 3:
                            defensaHeroe += puntosAAsignar;
                            System.out.println(ColoresANSI.ANSI_GREEN + "Defensa aumentada a " + defensaHeroe + "." + ColoresANSI.ANSI_RESET);
                            break;
                    }
                    puntosDisponibles -= puntosAAsignar;
                } else {
                    System.out.println(ColoresANSI.ANSI_RED + "Cantidad de puntos no valida. Debes elegir entre 1 y " + puntosDisponibles + "." + ColoresANSI.ANSI_RESET);
                }
            } else {
                System.out.println(ColoresANSI.ANSI_RED + "Opcion no valida. Selecciona 1, 2 o 3." + ColoresANSI.ANSI_RESET);
            }
        }

        // Estadísticas secundarias, Vidas e Inventario inicial tras el reparto
        int vidaActual = vidaMaxima;
        int nivel = 1;
        int experiencia = 0;
        int expSiguienteNivel = 100;
        int monedas = 50;
        int vidasHeroe = 3;
        String[] inventario = { "Pocion de vida", "Espada oxidada", "Escudo de madera", "Vacio", "Vacio" };

        // Base de datos de Enemigos (Arrays Paralelos)
        String[] enemigosNombres = { "Duende", "Lobo Salvaje", "Esqueleto", "Orco" };
        int[] enemigosVidaMax = { 30, 45, 60, 80 };
        int[] enemigosAtaque = { 8, 12, 15, 20 };

        // Variables de progresión del Boss Final
        int enemigosDerrotados = 0;
        final int ENEMIGOS_PARA_BOSS = 10;

        System.out.println("\nPersonaje creado con exito.");
        System.out.println("Estadisticas finales -> Vidas: " + vidasHeroe + " | Vida: " + vidaMaxima + " | Ataque: " + ataqueHeroe + " | Defensa: " + defensaHeroe);
        System.out.println(ColoresANSI.ANSI_CYAN + "=========================================================================================" + ColoresANSI.ANSI_RESET);

        boolean jugando = true;

        // Bucle principal del juego
        while (jugando) {
            System.out.println(ColoresANSI.ANSI_CYAN + "\n--- MENU PRINCIPAL ---" + ColoresANSI.ANSI_RESET);
            System.out.println("1. Explorar el reino (" + enemigosDerrotados + "/" + ENEMIGOS_PARA_BOSS + " derrotados)");
            System.out.println("2. Consultar Estadisticas");
            System.out.println("3. Ver Inventario / Usar Objeto");
            System.out.println("4. Visitar la Tienda");
            System.out.println("5. Salir del juego");

            int opcion = LectorConsola.leerEntero(scanner, "Selecciona una opcion: ");

            switch (opcion) {
                case 1:
                    // --- SISTEMA DE EXPLORACIÓN Y COMBATE ---
                    if (vidaActual <= 0) {
                        System.out.println(ColoresANSI.ANSI_RED + "No puedes explorar sin vida. Debes descansar o curarte." + ColoresANSI.ANSI_RESET);
                        break;
                    }

                    String enemigo;
                    int enemigoVida;
                    int enemigoAtaque;
                    boolean esBoss = false;

                    if (enemigosDerrotados >= ENEMIGOS_PARA_BOSS) {
                        esBoss = true;
                        enemigo = "EL SEÑOR DE LAS SOMBRAS (BOSS FINAL)";
                        enemigoVida = 180;
                        enemigoAtaque = 28;
                        System.out.println(ColoresANSI.ANSI_RED + "\n¡¡ EL CIELO SE VUELVE NEGRO !!" + ColoresANSI.ANSI_RESET);
                        System.out.println("Has completado tu camino. Te enfrentas al enemigo definitivo: " + ColoresANSI.ANSI_RED + enemigo + ColoresANSI.ANSI_RESET);
                        ColoresANSI.mostrarAsciiEnemigo(enemigo);
                    } else {
                        int indiceEnemigo = random.nextInt(enemigosNombres.length);
                        enemigo = enemigosNombres[indiceEnemigo];
                        enemigoVida = enemigosVidaMax[indiceEnemigo];
                        enemigoAtaque = enemigosAtaque[indiceEnemigo];

                        System.out.println(ColoresANSI.ANSI_YELLOW + "\nExplorando el reino..." + ColoresANSI.ANSI_RESET);
                        System.out.println("Te has encontrado con un " + ColoresANSI.ANSI_RED + enemigo + ColoresANSI.ANSI_RESET + " (Vida: " + enemigoVida + ", Ataque: " + enemigoAtaque + ").");
                        ColoresANSI.mostrarAsciiEnemigo(enemigo);
                    }

                    boolean enCombate = true;

                    while (enCombate) {
                        System.out.println("\n----------------------------------------");
                        System.out.println("Vidas: " + ColoresANSI.ANSI_PURPLE + vidasHeroe + ColoresANSI.ANSI_RESET + " | Tu Vida: " + ColoresANSI.ANSI_GREEN + vidaActual + "/" + vidaMaxima + ColoresANSI.ANSI_RESET + " | Vida del " + enemigo + ": " + ColoresANSI.ANSI_RED + enemigoVida + ColoresANSI.ANSI_RESET);
                        System.out.println("1. Atacar");
                        System.out.println("2. Defenderse");
                        System.out.println("3. Usar Objeto (Inventario en Combate)");

                        int accion = LectorConsola.leerEntero(scanner, "Que deseas hacer?: ");
                        boolean seDefendio = false;
                        boolean turnoValido = true;

                        if (accion == 1) {
                            int dañoAlEnemigo = Math.max(1, ataqueHeroe + random.nextInt(5) - 2);
                            enemigoVida -= dañoAlEnemigo;
                            System.out.println("Atacas al " + enemigo + " y le infringes " + ColoresANSI.ANSI_GREEN + dañoAlEnemigo + ColoresANSI.ANSI_RESET + " de daño.");
                        } else if (accion == 2) {
                            seDefendio = true;
                            System.out.println(ColoresANSI.ANSI_CYAN + "Te pones en guardia. Tu defensa aumentara este turno." + ColoresANSI.ANSI_RESET);
                        } else if (accion == 3) {
                            System.out.println(ColoresANSI.ANSI_CYAN + "\n --- INVENTARIO EN COMBATE ---" + ColoresANSI.ANSI_RESET);
                            for (int i = 0; i < inventario.length; i++) {
                                System.out.println((i + 1) + ". " + inventario[i]);
                            }
                            int opcionCancelar = inventario.length + 1;
                            System.out.println(opcionCancelar + ". Cancelar y volver");

                            int slot = LectorConsola.leerEntero(scanner, "Selecciona un objeto para usar: ");

                            if (slot >= 1 && slot <= inventario.length) {
                                String objetoSeleccionado = inventario[slot - 1];
                                if (objetoSeleccionado.equals("Pocion de vida")) {
                                    if (vidaActual == vidaMaxima) {
                                        System.out.println(ColoresANSI.ANSI_YELLOW + "Tu vida ya esta al maximo. No gastas el objeto." + ColoresANSI.ANSI_RESET);
                                        turnoValido = false;
                                    } else {
                                        vidaActual = Math.min(vidaMaxima, vidaActual + 40);
                                        inventario[slot - 1] = "Vacio";
                                        System.out.println(ColoresANSI.ANSI_GREEN + "Te has tomado la Pocion de vida en mitad del combate. Recuperas hasta 40 PV. Vida actual: " + vidaActual + ColoresANSI.ANSI_RESET);
                                    }
                                } else if (objetoSeleccionado.equals("Vacio")) {
                                    System.out.println(ColoresANSI.ANSI_RED + "No hay ningun objeto en ese hueco." + ColoresANSI.ANSI_RESET);
                                    turnoValido = false;
                                } else {
                                    System.out.println(ColoresANSI.ANSI_YELLOW + "Ese objeto es pasivo, no se puede activar de forma manual. Elige otra opcion." + ColoresANSI.ANSI_RESET);
                                    turnoValido = false;
                                }
                            } else if (slot == opcionCancelar) {
                                System.out.println("Cancelando uso de objeto. Volviendo a las opciones de combate...");
                                turnoValido = false;
                            } else {
                                System.out.println(ColoresANSI.ANSI_RED + "Opcion invalida. Introduce un numero del 1 al " + opcionCancelar + "." + ColoresANSI.ANSI_RESET);
                                turnoValido = false;
                            }
                        } else {
                            System.out.println(ColoresANSI.ANSI_RED + "Opcion invalida. Pierdes el turno por dudar." + ColoresANSI.ANSI_RESET);
                        }

                        if (!turnoValido) {
                            continue;
                        }

                        if (enemigoVida <= 0) {
                            System.out.println(ColoresANSI.ANSI_GREEN + "\nHas derrotado al " + enemigo + "." + ColoresANSI.ANSI_RESET);
                            if (esBoss) {
                                System.out.println(ColoresANSI.ANSI_GREEN + "\n========================================================");
                                System.out.println(" ¡¡ ENHORABUENA, " + nombreHeroe.toUpperCase() + " !!");
                                System.out.println(" Has derrotado al Señor de las Sombras y salvado el reino.");
                                System.out.println(" ¡HAS GANADO EL JUEGO!");
                                System.out.println("========================================================" + ColoresANSI.ANSI_RESET);
                                jugando = false;
                                enCombate = false;
                                break;
                            }
                            enemigosDerrotados++;
                            int monedasGanadas = random.nextInt(15) + 10;
                            int expGanada = random.nextInt(20) + 20;
                            monedas += monedasGanadas;
                            experiencia += expGanada;
                            System.out.println(ColoresANSI.ANSI_YELLOW + "Encontraste " + monedasGanadas + " monedas." + ColoresANSI.ANSI_RESET);
                            System.out.println(ColoresANSI.ANSI_CYAN + "Ganaste " + expGanada + " puntos de experiencia." + ColoresANSI.ANSI_RESET);

                            if (experiencia >= expSiguienteNivel) {
                                nivel++;
                                experiencia -= expSiguienteNivel;
                                expSiguienteNivel += 50;
                                vidaMaxima += 20;
                                vidaActual = vidaMaxima;
                                ataqueHeroe += 2;
                                defensaHeroe += 1;
                                System.out.println(ColoresANSI.ANSI_GREEN + "\n ¡SUBISTE DE NIVEL! Ahora eres Nivel " + nivel);
                                System.out.println("Estadisticas aumentadas de forma permanente." + ColoresANSI.ANSI_RESET);
                            }
                            enCombate = false;
                            break;
                        }

                        System.out.println(ColoresANSI.ANSI_RED + "\nEl " + enemigo + " se prepara para atacar..." + ColoresANSI.ANSI_RESET);
                        int defensaTotal = seDefendio ? (defensaHeroe * 2) : defensaHeroe;
                        int dañoAlHeroe = Math.max(1, enemigoAtaque - defensaTotal + random.nextInt(3) - 1);
                        vidaActual -= dañoAlHeroe;
                        System.out.println("El " + enemigo + " te inflige " + ColoresANSI.ANSI_RED + dañoAlHeroe + " de daño." + ColoresANSI.ANSI_RESET);

                        if (vidaActual <= 0) {
                            vidasHeroe--;
                            System.out.println(ColoresANSI.ANSI_RED + "\nHas sido derrotado por el " + enemigo + "..." + ColoresANSI.ANSI_RESET);
                            System.out.println("¡Has perdido una vida! Vidas restantes: " + ColoresANSI.ANSI_PURPLE + vidasHeroe + "/3" + ColoresANSI.ANSI_RESET);

                            if (vidasHeroe <= 0) {
                                System.out.println(ColoresANSI.ANSI_RED + "\n========================================================");
                                System.out.println("                     GAME OVER                          ");
                                System.out.println("        Te has quedado sin vidas. Has muerto.           ");
                                System.out.println("========================================================" + ColoresANSI.ANSI_RESET);
                                jugando = false;
                                enCombate = false;
                                break;
                            }

                            if (esBoss) {
                                System.out.println(ColoresANSI.ANSI_YELLOW + "El Boss te ha destrozado. El contador de enemigos derrotados se resetea a 5." + ColoresANSI.ANSI_RESET);
                                enemigosDerrotados = 5;
                            }
                            System.out.println(ColoresANSI.ANSI_YELLOW + "Unos aldeanos te rescatan, pierdes la mitad de tus monedas y recuperas algo de salud." + ColoresANSI.ANSI_RESET);
                            monedas /= 2;
                            vidaActual = vidaMaxima / 2;
                            enCombate = false;
                        }
                    }
                    break;
                case 2:
                    // --- CONSULTAR ESTADÍSTICAS ---
                    System.out.println(ColoresANSI.ANSI_CYAN + "╔════════════════════════════════════════╗");
                    System.out.printf("║ ESTADISTICAS: %-24s ║\n", nombreHeroe.toUpperCase());
                    System.out.println("╠════════════════════════════════════════╣");
                    System.out.printf("║ Vidas:       %-25s ║\n", vidasHeroe + " / 3");
                    System.out.printf("║ Nivel:       %-25d ║\n", nivel);
                    System.out.printf("║ Experiencia: %-25s ║\n", experiencia + "/" + expSiguienteNivel);
                    System.out.printf("║ Vida Actual: %-25s ║\n", vidaActual + "/" + vidaMaxima);
                    System.out.printf("║ Ataque:      %-25d ║\n", ataqueHeroe);
                    System.out.printf("║ Defensa:     %-25d ║\n", defensaHeroe);
                    System.out.printf("║ Monedas:     %-25d ║\n", monedas);
                    System.out.println("╚════════════════════════════════════════╝" + ColoresANSI.ANSI_RESET);
                    break;
                case 3:
                    // --- VER E INTERACTUAR CON EL INVENTARIO ---
                    System.out.println(ColoresANSI.ANSI_CYAN + "\n --- INVENTARIO ---" + ColoresANSI.ANSI_RESET);
                    for (int i = 0; i < inventario.length; i++) {
                        System.out.println((i + 1) + ". " + inventario[i]);
                    }
                    int slotMenu = inventario.length + 1;
                    System.out.println(slotMenu + ". Volver al menu");

                    int slot = LectorConsola.leerEntero(scanner, "Selecciona un objeto para usar: ");

                    if (slot >= 1 && slot <= inventario.length) {
                        String objetoSeleccionado = inventario[slot - 1];
                        if (objetoSeleccionado.equals("Pocion de vida")) {
                            if (vidaActual == vidaMaxima) {
                                System.out.println(ColoresANSI.ANSI_YELLOW + "Tu vida ya esta al maximo." + ColoresANSI.ANSI_RESET);
                            } else {
                                vidaActual = Math.min(vidaMaxima, vidaActual + 40);
                                inventario[slot - 1] = "Vacio";
                                System.out.println(ColoresANSI.ANSI_GREEN + "Te has tomado la Pocion de vida. Recuperas hasta 40 PV. Vida actual: " + vidaActual + ColoresANSI.ANSI_RESET);
                            }
                        } else if (objetoSeleccionado.equals("Vacio")) {
                            System.out.println(ColoresANSI.ANSI_RED + "No hay ningun objeto en ese hueco." + ColoresANSI.ANSI_RESET);
                        } else {
                            System.out.println("El objeto '" + objetoSeleccionado + "' se equipa automaticamente (efecto pasivo ya aplicado).");
                        }
                    }
                    break;
                case 4:
                    // --- SISTEMA DE TIENDA ---
                    boolean enTienda = true;
                    while (enTienda) {
                        System.out.println(ColoresANSI.ANSI_CYAN + "\n --- TIENDA DEL REINO ---" + ColoresANSI.ANSI_RESET);
                        System.out.println("Tus Monedas: " + ColoresANSI.ANSI_YELLOW + monedas + ColoresANSI.ANSI_RESET);
                        System.out.println("1. Pocion de vida (20 monedas) [+40 PV]");
                        System.out.println("2. Dagas afiladas (40 monedas) [+2 ATQ] (Reemplaza arma)");
                        System.out.println("3. Escudo reforzado (45 monedas) [+2 DEF] (Reemplaza escudo)");
                        System.out.println("4. Salir de la tienda");

                        int opcionTienda = LectorConsola.leerEntero(scanner, "Que deseas comprar?: ");

                        switch (opcionTienda) {
                            case 1:
                                if (monedas >= 20) {
                                    int huecoVacio = -1;
                                    for (int i = 0; i < inventario.length; i++) {
                                        if (inventario[i].equals("Vacio")) {
                                            huecoVacio = i;
                                            break;
                                        }
                                    }
                                    if (huecoVacio != -1) {
                                        monedas -= 20;
                                        inventario[huecoVacio] = "Pocion de vida";
                                        System.out.println(ColoresANSI.ANSI_GREEN + "¡Compraste una Pocion de vida!" + ColoresANSI.ANSI_RESET);
                                    } else {
                                        System.out.println(ColoresANSI.ANSI_RED + "No tienes espacio en tu inventario." + ColoresANSI.ANSI_RESET);
                                    }
                                } else {
                                    System.out.println(ColoresANSI.ANSI_RED + "No tienes suficientes monedas." + ColoresANSI.ANSI_RESET);
                                }
                                break;
                            case 2:
                                boolean tieneDagas = false;
                                for (int i = 0; i < inventario.length; i++) {
                                    if (inventario[i].equals("Dagas afiladas")) {
                                        tieneDagas = true;
                                        break;
                                    }
                                }

                                if (tieneDagas) {
                                    System.out.println(ColoresANSI.ANSI_YELLOW + "Ya posees las Dagas afiladas. No puedes comprarlas de nuevo." + ColoresANSI.ANSI_RESET);
                                } else if (monedas >= 40) {
                                    int posEspada = -1;
                                    for (int i = 0; i < inventario.length; i++) {
                                        if (inventario[i].equals("Espada oxidada")) {
                                            posEspada = i;
                                            break;
                                        }
                                    }
                                    if (posEspada != -1) {
                                        monedas -= 40;
                                        ataqueHeroe += 4;
                                        inventario[posEspada] = "Dagas afiladas";
                                        System.out.println(ColoresANSI.ANSI_GREEN + "¡Compraste las Dagas afiladas! Tu ataque aumenta de forma equilibrada." + ColoresANSI.ANSI_RESET);
                                    } else {
                                        System.out.println(ColoresANSI.ANSI_RED + "No tienes la Espada oxidada en el inventario para realizar el reemplazo." + ColoresANSI.ANSI_RESET);
                                    }
                                } else {
                                    System.out.println(ColoresANSI.ANSI_RED + "No tienes suficientes monedas." + ColoresANSI.ANSI_RESET);
                                }
                                break;
                            case 3:
                                boolean tieneEscudoReforzado = false;
                                for (int i = 0; i < inventario.length; i++) {
                                    if (inventario[i].equals("Escudo reforzado")) {
                                        tieneEscudoReforzado = true;
                                        break;
                                    }
                                }

                                if (tieneEscudoReforzado) {
                                    System.out.println(ColoresANSI.ANSI_YELLOW + "Ya posees el Escudo reforzado. No puedes comprarlo de nuevo." + ColoresANSI.ANSI_RESET);
                                } else if (monedas >= 45) {
                                    int posEscudo = -1;
                                    for (int i = 0; i < inventario.length; i++) {
                                        if (inventario[i].equals("Escudo de madera")) {
                                            posEscudo = i;
                                            break;
                                        }
                                    }
                                    if (posEscudo != -1) {
                                        monedas -= 45;
                                        defensaHeroe += 2;
                                        inventario[posEscudo] = "Escudo reforzado";
                                        System.out.println(ColoresANSI.ANSI_GREEN + "¡Compraste el Escudo reforzado! Tu defensa aumenta permanentemente." + ColoresANSI.ANSI_RESET);
                                    } else {
                                        System.out.println(ColoresANSI.ANSI_RED + "No tienes el Escudo de madera en el inventario para realizar el reemplazo." + ColoresANSI.ANSI_RESET);
                                    }
                                } else {
                                    System.out.println(ColoresANSI.ANSI_RED + "No tienes suficientes monedas." + ColoresANSI.ANSI_RESET);
                                }
                                break;
                            case 4:
                                enTienda = false;
                                break;
                            default:
                                System.out.println(ColoresANSI.ANSI_RED + "Opcion no valida." + ColoresANSI.ANSI_RESET);
                                break;
                        }
                    }
                    break;
                case 5:
                    // --- SALIR ---
                    System.out.println("Gracias por jugar, " + nombreHeroe + ". Tu aventura termina aqui por hoy.");
                    jugando = false;
                    break;
                default:
                    System.out.println(ColoresANSI.ANSI_RED + "Opcion no valida. Elige una opcion entre 1 y 5." + ColoresANSI.ANSI_RESET);
                    break;
            }
        }
        scanner.close();
    }
}