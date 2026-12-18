import java.util.Random;
import java.util.Scanner;
import util.ColoresANSI;
import util.LectorConsola;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        final int ENEMIGOS_BOSS = 10;

        // Variables locales del héroe (sin variables globales)
        String nombreHeroe = "Aventurero";
        int vidaMaxima = 80;
        int ataqueHeroe = 10;
        int defensaHeroe = 3;
        int vidaActual = 80;
        int nivel = 1;
        int experiencia = 0;
        int expSiguienteNivel = 100;
        int monedas = 50;
        int vidasHeroe = 3;
        int enemigosDerrotados = 0;

        // Inventario inicial
        String[] inventario = { "Pocion de vida", "Espada oxidada", "Escudo de madera", "Vacio", "Vacio" };

        // Base de datos de Enemigos (Arrays Paralelos)
        String[] enemigosNombres = { "Duende", "Lobo Salvaje", "Esqueleto", "Orco" };
        int[] enemigosVidaMax = { 30, 45, 60, 80 };
        int[] enemigosAtaque = { 8, 12, 15, 20 };

        // --- SISTEMA DE CREACIÓN DE PERSONAJE ---
        nombreHeroe = pedirNombreHeroe(scanner, nombreHeroe);

        int[] statsCreadas = crearPersonaje(scanner, vidaMaxima, ataqueHeroe, defensaHeroe);
        vidaMaxima = statsCreadas[0];
        ataqueHeroe = statsCreadas[1];
        defensaHeroe = statsCreadas[2];
        vidaActual = vidaMaxima;

        System.out.println("\nPersonaje creado con exito.");
        System.out.println("Estadisticas finales -> Vidas: " + vidasHeroe + " | Vida: " + vidaMaxima + " | Ataque: " + ataqueHeroe + " | Defensa: " + defensaHeroe);
        System.out.println(ColoresANSI.CYAN + "=========================================================================================" + ColoresANSI.RESET);

        boolean jugando = true;

        // Bucle principal del juego
        while (jugando) {
            mostrarMenu(enemigosDerrotados, ENEMIGOS_BOSS);
            int opcion = LectorConsola.leerEntero(scanner, "Selecciona una opcion: ");

            // { jugandoInt, vidaMaxima, ataque, defensa, vidaActual, nivel, exp, expSig, monedas, vidas, enemigosDerrotados }
            int[] estado = ejecutarOpcion(opcion, scanner, random, nombreHeroe, vidaMaxima, ataqueHeroe, defensaHeroe, vidaActual, nivel, experiencia, expSiguienteNivel, monedas, vidasHeroe, enemigosDerrotados, ENEMIGOS_BOSS, inventario, enemigosNombres, enemigosVidaMax, enemigosAtaque);

            jugando = estado[0] == 1;
            vidaMaxima = estado[1];
            ataqueHeroe = estado[2];
            defensaHeroe = estado[3];
            vidaActual = estado[4];
            nivel = estado[5];
            experiencia = estado[6];
            expSiguienteNivel = estado[7];
            monedas = estado[8];
            vidasHeroe = estado[9];
            enemigosDerrotados = estado[10];
        }

        scanner.close();
    }

    private static int[] ejecutarOpcion(int opcion, Scanner scanner, Random random, String nombreHeroe, int vidaMaxima, int ataqueHeroe, int defensaHeroe, int vidaActual, int nivel, int experiencia, int expSiguienteNivel, int monedas, int vidasHeroe, int enemigosDerrotados, int ENEMIGOS_BOSS, String[] inventario, String[] enemigosNombres, int[] enemigosVidaMax, int[] enemigosAtaque) {
        int jugandoInt = 1;

        switch (opcion) {
            case 1:
                int[] estadoTrasExplorar = explorarReino( scanner, random, nombreHeroe, vidaMaxima, ataqueHeroe, defensaHeroe, vidaActual, nivel, experiencia, expSiguienteNivel, monedas, vidasHeroe, enemigosDerrotados, ENEMIGOS_BOSS, inventario, enemigosNombres, enemigosVidaMax, enemigosAtaque);
                jugandoInt = estadoTrasExplorar[0];
                vidaMaxima = estadoTrasExplorar[1];
                ataqueHeroe = estadoTrasExplorar[2];
                defensaHeroe = estadoTrasExplorar[3];
                vidaActual = estadoTrasExplorar[4];
                nivel = estadoTrasExplorar[5];
                experiencia = estadoTrasExplorar[6];
                expSiguienteNivel = estadoTrasExplorar[7];
                monedas = estadoTrasExplorar[8];
                vidasHeroe = estadoTrasExplorar[9];
                enemigosDerrotados = estadoTrasExplorar[10];
                break;

            case 2:
                consultarEstadisticas(nombreHeroe, vidasHeroe, nivel, experiencia, expSiguienteNivel, vidaActual, vidaMaxima, ataqueHeroe, defensaHeroe, monedas);
                break;

            case 3:
                vidaActual = gestionarInventario(scanner, vidaActual, vidaMaxima, inventario);
                break;

            case 4:
                int[] cambiosTienda = visitarTienda(scanner, monedas, ataqueHeroe, defensaHeroe, inventario);
                monedas = cambiosTienda[0];
                ataqueHeroe = cambiosTienda[1];
                defensaHeroe = cambiosTienda[2];
                break;

            case 5:
                jugandoInt = salirJuego(nombreHeroe) ? 1 : 0;
                break;

            default:
                System.out.println(ColoresANSI.RED + "Opcion no valida. Elige una opcion entre 1 y 5." + ColoresANSI.RESET);
                break;
        }

        return new int[] {jugandoInt, vidaMaxima, ataqueHeroe, defensaHeroe, vidaActual, nivel, experiencia, expSiguienteNivel, monedas, vidasHeroe, enemigosDerrotados};
    }

    private static String pedirNombreHeroe(Scanner scanner, String nombreActual) {
        System.out.println(ColoresANSI.CYAN + "========================================");
        System.out.println("     BIENVENIDO A DEAD SOULS            ");
        System.out.println("========================================" + ColoresANSI.RESET);
        System.out.print("Introduce el nombre de tu heroe: ");
        String entradaNombre = scanner.nextLine().trim();

        if (!entradaNombre.isEmpty()) {
            return entradaNombre;
        } else {
            System.out.println(ColoresANSI.YELLOW + "No has introducido ningun nombre. Se usara el predeterminado: " + nombreActual + ColoresANSI.RESET);
            return nombreActual;
        }
    }

    private static int[] crearPersonaje(Scanner scanner, int vidaMaxima, int ataqueHeroe, int defensaHeroe) {
        int puntosDisponibles = 10;

        System.out.println("\nTienes " + ColoresANSI.YELLOW + puntosDisponibles + ColoresANSI.RESET + " puntos para repartir en tus estadisticas.");
        System.out.println("Estadisticas base -> Vida: " + vidaMaxima + " | Ataque: " + ataqueHeroe + " | Defensa: " + defensaHeroe);

        while (puntosDisponibles > 0) {
            System.out.println("\nTe quedan [" + ColoresANSI.YELLOW + puntosDisponibles + ColoresANSI.RESET + "] puntos disponibles.");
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
                            System.out.println(ColoresANSI.GREEN + "Vida Maxima aumentada a " + vidaMaxima + "." + ColoresANSI.RESET);
                            break;
                        case 2:
                            ataqueHeroe += (puntosAAsignar * 2);
                            System.out.println(ColoresANSI.GREEN + "Ataque aumentado a " + ataqueHeroe + "." + ColoresANSI.RESET);
                            break;
                        case 3:
                            defensaHeroe += puntosAAsignar;
                            System.out.println(ColoresANSI.GREEN + "Defensa aumentada a " + defensaHeroe + "." + ColoresANSI.RESET);
                            break;
                    }
                    puntosDisponibles -= puntosAAsignar;
                } else {
                    System.out.println(ColoresANSI.RED + "Cantidad de puntos no valida. Debes elegir entre 1 y " + puntosDisponibles + "." + ColoresANSI.RESET);
                }
            } else {
                System.out.println(ColoresANSI.RED + "Opcion no valida. Selecciona 1, 2 o 3." + ColoresANSI.RESET);
            }
        }

        return new int[] { vidaMaxima, ataqueHeroe, defensaHeroe };
    }

    private static void mostrarMenu(int enemigosDerrotados, int ENEMIGOS_BOSS) {
        System.out.println(ColoresANSI.CYAN + "\n--- MENU PRINCIPAL ---" + ColoresANSI.RESET);
        System.out.println("1. Explorar el reino (" + enemigosDerrotados + "/" + ENEMIGOS_BOSS + " derrotados)");
        System.out.println("2. Consultar Estadisticas");
        System.out.println("3. Ver Inventario / Usar Objeto");
        System.out.println("4. Visitar la Tienda");
        System.out.println("5. Salir del juego");
    }

    private static int[] explorarReino(Scanner scanner, Random random, String nombreHeroe, int vidaMaxima, int ataqueHeroe, int defensaHeroe, int vidaActual, int nivel, int experiencia, int expSiguienteNivel, int monedas, int vidasHeroe, int enemigosDerrotados, int ENEMIGOS_BOSS, String[] inventario, String[] enemigosNombres, int[] enemigosVidaMax, int[] enemigosAtaque) {
        int jugandoInt = 1;

        if (vidaActual <= 0) {
            System.out.println(ColoresANSI.RED + "No puedes explorar sin vida. Debes descansar o curarte." + ColoresANSI.RESET);
        } else {
            String enemigo;
            int enemigoVida;
            int enemigoAtaque;
            boolean esBoss = false;

            if (enemigosDerrotados >= ENEMIGOS_BOSS) {
                esBoss = true;
                enemigo = "EL SEÑOR DE LAS SOMBRAS (BOSS FINAL)";
                enemigoVida = 180;
                enemigoAtaque = 28;
                System.out.println(ColoresANSI.RED + "\n¡¡ EL CIELO SE VUELVE NEGRO !!" + ColoresANSI.RESET);
                System.out.println("Has completado tu camino. Te enfrentas al enemigo definitivo: " + ColoresANSI.RED + enemigo + ColoresANSI.RESET);
                ColoresANSI.mostrarAsciiEnemigo(enemigo);
            } else {
                int indiceEnemigo = random.nextInt(enemigosNombres.length);
                enemigo = enemigosNombres[indiceEnemigo];
                enemigoVida = enemigosVidaMax[indiceEnemigo];
                enemigoAtaque = enemigosAtaque[indiceEnemigo];

                System.out.println(ColoresANSI.YELLOW + "\nExplorando el reino..." + ColoresANSI.RESET);
                System.out.println("Te has encontrado con un " + ColoresANSI.RED + enemigo + ColoresANSI.RESET + " (Vida: " + enemigoVida + ", Ataque: " + enemigoAtaque + ").");
                ColoresANSI.mostrarAsciiEnemigo(enemigo);
            }

            int[] resCombate = combatirEnemigo(scanner, random, nombreHeroe, vidaMaxima, ataqueHeroe, defensaHeroe, vidaActual, nivel, experiencia, expSiguienteNivel, monedas, vidasHeroe, enemigosDerrotados, inventario, enemigo, enemigoVida, enemigoAtaque, esBoss);

            jugandoInt = resCombate[0];
            vidaMaxima = resCombate[1];
            ataqueHeroe = resCombate[2];
            defensaHeroe = resCombate[3];
            vidaActual = resCombate[4];
            nivel = resCombate[5];
            experiencia = resCombate[6];
            expSiguienteNivel = resCombate[7];
            monedas = resCombate[8];
            vidasHeroe = resCombate[9];
            enemigosDerrotados = resCombate[10];
        }

        return new int[] { jugandoInt, vidaMaxima, ataqueHeroe, defensaHeroe, vidaActual, nivel, experiencia, expSiguienteNivel, monedas, vidasHeroe, enemigosDerrotados };
    }

    private static int[] combatirEnemigo(Scanner scanner, Random random, String nombreHeroe, int vidaMaxima, int ataqueHeroe, int defensaHeroe, int vidaActual, int nivel, int experiencia, int expSiguienteNivel, int monedas, int vidasHeroe, int enemigosDerrotados, String[] inventario, String enemigo, int enemigoVida, int enemigoAtaque, boolean esBoss) {
        int jugandoInt = 1;
        boolean enCombate = true;

        while (enCombate) {
            System.out.println("\n----------------------------------------");
            System.out.println("Vidas: " + ColoresANSI.PURPLE + vidasHeroe + ColoresANSI.RESET + " | Tu Vida: " + ColoresANSI.GREEN + vidaActual + "/" + vidaMaxima + ColoresANSI.RESET + " | Vida del " + enemigo + ": " + ColoresANSI.RED + enemigoVida + ColoresANSI.RESET);
            System.out.println("1. Atacar");
            System.out.println("2. Defenderse");
            System.out.println("3. Usar Objeto (Inventario en Combate)");

            int accion = LectorConsola.leerEntero(scanner, "Que deseas hacer?: ");
            boolean seDefendio = false;
            boolean turnoValido = true;

            if (accion == 1) {
                int dañoAlEnemigo = Math.max(1, ataqueHeroe + random.nextInt(5) - 2);
                enemigoVida -= dañoAlEnemigo;
                System.out.println("Atacas al " + enemigo + " y le infringes " + ColoresANSI.GREEN + dañoAlEnemigo + ColoresANSI.RESET + " de daño.");
            } else if (accion == 2) {
                seDefendio = true;
                System.out.println(ColoresANSI.CYAN + "Te pones en guardia. Tu defensa aumentara este turno." + ColoresANSI.RESET);
            } else if (accion == 3) {
                int[] resPocion = usarObjetoEnCombate(scanner, vidaActual, vidaMaxima, inventario);
                vidaActual = resPocion[0];
                turnoValido = resPocion[1] == 1;
            } else {
                System.out.println(ColoresANSI.RED + "Opcion invalida. Pierdes el turno por dudar." + ColoresANSI.RESET);
            }

            if (turnoValido) {
                if (enemigoVida <= 0) {
                    int[] resVictoria = resolverVictoria(random, nombreHeroe, vidaMaxima, ataqueHeroe, defensaHeroe, vidaActual, nivel, experiencia, expSiguienteNivel, monedas, enemigosDerrotados, enemigo, esBoss);
                    jugandoInt = resVictoria[0];
                    vidaMaxima = resVictoria[1];
                    ataqueHeroe = resVictoria[2];
                    defensaHeroe = resVictoria[3];
                    vidaActual = resVictoria[4];
                    nivel = resVictoria[5];
                    experiencia = resVictoria[6];
                    expSiguienteNivel = resVictoria[7];
                    monedas = resVictoria[8];
                    enemigosDerrotados = resVictoria[9];
                    enCombate = false;
                } else {
                    System.out.println(ColoresANSI.RED + "\nEl " + enemigo + " se prepara para atacar..." + ColoresANSI.RESET);
                    int defensaTotal = seDefendio ? (defensaHeroe * 2) : defensaHeroe;
                    int dañoAlHeroe = Math.max(1, enemigoAtaque - defensaTotal + random.nextInt(3) - 1);
                    vidaActual -= dañoAlHeroe;
                    System.out.println("El " + enemigo + " te inflige " + ColoresANSI.RED + dañoAlHeroe + " de daño." + ColoresANSI.RESET);

                    if (vidaActual <= 0) {
                        int[] resDerrota = resolverDerrota(vidaMaxima, vidaActual, monedas, vidasHeroe, enemigosDerrotados, enemigo, esBoss);
                        jugandoInt = resDerrota[0];
                        vidaActual = resDerrota[1];
                        monedas = resDerrota[2];
                        vidasHeroe = resDerrota[3];
                        enemigosDerrotados = resDerrota[4];
                        enCombate = false;
                    }
                }
            }
        }

        return new int[] { jugandoInt, vidaMaxima, ataqueHeroe, defensaHeroe, vidaActual, nivel, experiencia, expSiguienteNivel, monedas, vidasHeroe, enemigosDerrotados };
    }

    private static int[] usarObjetoEnCombate(Scanner scanner, int vidaActual, int vidaMaxima, String[] inventario) {
        int turnoValidoInt = 0;

        System.out.println(ColoresANSI.CYAN + "\n --- INVENTARIO EN COMBATE ---" + ColoresANSI.RESET);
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
                    System.out.println(ColoresANSI.YELLOW + "Tu vida ya esta al maximo. No gastas el objeto." + ColoresANSI.RESET);
                } else {
                    vidaActual = Math.min(vidaMaxima, vidaActual + 40);
                    inventario[slot - 1] = "Vacio";
                    System.out.println(ColoresANSI.GREEN + "Te has tomado la Pocion de vida en mitad del combate. Recuperas hasta 40 PV. Vida actual: " + vidaActual + ColoresANSI.RESET);
                    turnoValidoInt = 1;
                }
            } else if (objetoSeleccionado.equals("Vacio")) {
                System.out.println(ColoresANSI.RED + "No hay ningun objeto en ese hueco." + ColoresANSI.RESET);
            } else {
                System.out.println(ColoresANSI.YELLOW + "Ese objeto es pasivo, no se puede activar de forma manual. Elige otra opcion." + ColoresANSI.RESET);
            }
        } else if (slot == opcionCancelar) {
            System.out.println("Cancelando uso de objeto. Volviendo a las opciones de combate...");
        } else {
            System.out.println(ColoresANSI.RED + "Opcion invalida. Introduce un numero del 1 al " + opcionCancelar + "." + ColoresANSI.RESET);
        }

        return new int[] { vidaActual, turnoValidoInt };
    }

    private static int[] resolverVictoria(Random random, String nombreHeroe, int vidaMaxima, int ataqueHeroe, int defensaHeroe, int vidaActual, int nivel, int experiencia, int expSiguienteNivel, int monedas, int enemigosDerrotados, String enemigo, boolean esBoss) {
        int jugandoInt = 1;

        System.out.println(ColoresANSI.GREEN + "\nHas derrotado al " + enemigo + "." + ColoresANSI.RESET);
        if (esBoss) {
            System.out.println(ColoresANSI.GREEN + "\n========================================================");
            System.out.println(" ¡¡ ENHORABUENA, " + nombreHeroe.toUpperCase() + " !!");
            System.out.println(" Has derrotado al Señor de las Sombras y salvado el reino.");
            System.out.println(" ¡HAS GANADO EL JUEGO!");
            System.out.println("========================================================" + ColoresANSI.RESET);
            jugandoInt = 0;
        } else {
            enemigosDerrotados++;
            int monedasGanadas = random.nextInt(15) + 10;
            int expGanada = random.nextInt(20) + 20;
            monedas += monedasGanadas;
            experiencia += expGanada;
            System.out.println(ColoresANSI.YELLOW + "Encontraste " + monedasGanadas + " monedas." + ColoresANSI.RESET);
            System.out.println(ColoresANSI.CYAN + "Ganaste " + expGanada + " puntos de experiencia." + ColoresANSI.RESET);

            if (experiencia >= expSiguienteNivel) {
                nivel++;
                experiencia -= expSiguienteNivel;
                expSiguienteNivel += 50;
                vidaMaxima += 20;
                vidaActual = vidaMaxima;
                ataqueHeroe += 2;
                defensaHeroe += 1;
                System.out.println(ColoresANSI.GREEN + "\n ¡SUBISTE DE NIVEL! Ahora eres Nivel " + nivel);
                System.out.println("Estadisticas aumentadas de forma permanente." + ColoresANSI.RESET);
            }
        }

        return new int[] { jugandoInt, vidaMaxima, ataqueHeroe, defensaHeroe, vidaActual, nivel, experiencia, expSiguienteNivel, monedas, enemigosDerrotados };
    }

    private static int[] resolverDerrota(int vidaMaxima, int vidaActual, int monedas, int vidasHeroe, int enemigosDerrotados, String enemigo, boolean esBoss) {
        int jugandoInt = 1;

        vidasHeroe--;
        System.out.println(ColoresANSI.RED + "\nHas sido derrotado por el " + enemigo + "..." + ColoresANSI.RESET);
        System.out.println("¡Has perdido una vida! Vidas restantes: " + ColoresANSI.PURPLE + vidasHeroe + "/3" + ColoresANSI.RESET);

        if (vidasHeroe <= 0) {
            System.out.println(ColoresANSI.RED + "\n========================================================");
            System.out.println("                     GAME OVER                          ");
            System.out.println("        Te has quedado sin vidas. Has muerto.           ");
            System.out.println("========================================================" + ColoresANSI.RESET);
            jugandoInt = 0;
        } else {
            if (esBoss) {
                System.out.println(ColoresANSI.YELLOW + "El Boss te ha destrozado. El contador de enemigos derrotados se resetea a 5." + ColoresANSI.RESET);
                enemigosDerrotados = 5;
            }
            System.out.println(ColoresANSI.YELLOW + "Unos aldeanos te rescatan, pierdes la mitad de tus monedas y recuperas algo de salud." + ColoresANSI.RESET);
            monedas /= 2;
            vidaActual = vidaMaxima / 2;
        }

        return new int[] { jugandoInt, vidaActual, monedas, vidasHeroe, enemigosDerrotados };
    }

    private static void consultarEstadisticas(String nombreHeroe, int vidasHeroe, int nivel, int experiencia, int expSiguienteNivel, int vidaActual, int vidaMaxima, int ataqueHeroe, int defensaHeroe, int monedas) {
        System.out.println(ColoresANSI.CYAN + "╔════════════════════════════════════════╗");
        System.out.printf("║ ESTADISTICAS: %-24s ║\n", nombreHeroe.toUpperCase());
        System.out.println("╠════════════════════════════════════════╣");
        System.out.printf("║ Vidas:       %-25s ║\n", vidasHeroe + " / 3");
        System.out.printf("║ Nivel:       %-25d ║\n", nivel);
        System.out.printf("║ Experiencia: %-25s ║\n", experiencia + "/" + expSiguienteNivel);
        System.out.printf("║ Vida Actual: %-25s ║\n", vidaActual + "/" + vidaMaxima);
        System.out.printf("║ Ataque:      %-25d ║\n", ataqueHeroe);
        System.out.printf("║ Defensa:     %-25d ║\n", defensaHeroe);
        System.out.printf("║ Monedas:     %-25d ║\n", monedas);
        System.out.println("╚════════════════════════════════════════╝" + ColoresANSI.RESET);
    }

    private static int gestionarInventario(Scanner scanner, int vidaActual, int vidaMaxima, String[] inventario) {
        System.out.println(ColoresANSI.CYAN + "\n --- INVENTARIO ---" + ColoresANSI.RESET);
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
                    System.out.println(ColoresANSI.YELLOW + "Tu vida ya esta al maximo." + ColoresANSI.RESET);
                } else {
                    vidaActual = Math.min(vidaMaxima, vidaActual + 40);
                    inventario[slot - 1] = "Vacio";
                    System.out.println(ColoresANSI.GREEN + "Te has tomado la Pocion de vida. Recuperas hasta 40 PV. Vida actual: " + vidaActual + ColoresANSI.RESET);
                }
            } else if (objetoSeleccionado.equals("Vacio")) {
                System.out.println(ColoresANSI.RED + "No hay ningun objeto en ese hueco." + ColoresANSI.RESET);
            } else {
                System.out.println("El objeto '" + objetoSeleccionado + "' se equipa automaticamente (efecto pasivo ya aplicado).");
            }
        }

        return vidaActual;
    }

    private static int[] visitarTienda(Scanner scanner, int monedas, int ataqueHeroe, int defensaHeroe, String[] inventario) {
        boolean enTienda = true;

        while (enTienda) {
            System.out.println(ColoresANSI.CYAN + "\n --- TIENDA DEL REINO ---" + ColoresANSI.RESET);
            System.out.println("Tus Monedas: " + ColoresANSI.YELLOW + monedas + ColoresANSI.RESET);
            System.out.println("1. Pocion de vida (20 monedas) [+40 PV]");
            System.out.println("2. Dagas afiladas (40 monedas) [+2 ATQ] (Reemplaza arma)");
            System.out.println("3. Escudo reforzado (45 monedas) [+2 DEF] (Reemplaza escudo)");
            System.out.println("4. Salir de la tienda");

            int opcionTienda = LectorConsola.leerEntero(scanner, "Que deseas comprar?: ");

            switch (opcionTienda) {
                case 1:
                    monedas = comprarPocion(monedas, inventario);
                    break;
                case 2:
                    int[] resDagas = comprarDagasAfiladas(monedas, ataqueHeroe, inventario);
                    monedas = resDagas[0];
                    ataqueHeroe = resDagas[1];
                    break;
                case 3:
                    int[] resEscudo = comprarEscudoReforzado(monedas, defensaHeroe, inventario);
                    monedas = resEscudo[0];
                    defensaHeroe = resEscudo[1];
                    break;
                case 4:
                    enTienda = false;
                    break;
                default:
                    System.out.println(ColoresANSI.RED + "Opcion no valida." + ColoresANSI.RESET);
                    break;
            }
        }

        return new int[] { monedas, ataqueHeroe, defensaHeroe };
    }

    private static int buscarIndice(String[] inventario, String nombreObjeto) {
        int indice = -1;
        for (int i = 0; i < inventario.length; i++) {
            if (indice == -1 && inventario[i].equals(nombreObjeto)) {
                indice = i;
            }
        }
        return indice;
    }

    private static int comprarPocion(int monedas, String[] inventario) {
        if (monedas >= 20) {
            int huecoVacio = buscarIndice(inventario, "Vacio");
            if (huecoVacio != -1) {
                monedas -= 20;
                inventario[huecoVacio] = "Pocion de vida";
                System.out.println(ColoresANSI.GREEN + "¡Compraste una Pocion de vida!" + ColoresANSI.RESET);
            } else {
                System.out.println(ColoresANSI.RED + "No tienes espacio en tu inventario." + ColoresANSI.RESET);
            }
        } else {
            System.out.println(ColoresANSI.RED + "No tienes suficientes monedas." + ColoresANSI.RESET);
        }
        return monedas;
    }

    private static int[] comprarDagasAfiladas(int monedas, int ataqueHeroe, String[] inventario) {
        boolean tieneDagas = buscarIndice(inventario, "Dagas afiladas") != -1;

        if (tieneDagas) {
            System.out.println(ColoresANSI.YELLOW + "Ya posees las Dagas afiladas. No puedes comprarlas de nuevo." + ColoresANSI.RESET);
        } else if (monedas >= 40) {
            int posEspada = buscarIndice(inventario, "Espada oxidada");
            if (posEspada != -1) {
                monedas -= 40;
                ataqueHeroe += 4;
                inventario[posEspada] = "Dagas afiladas";
                System.out.println(ColoresANSI.GREEN + "¡Compraste las Dagas afiladas! Tu ataque aumenta de forma equilibrada." + ColoresANSI.RESET);
            } else {
                System.out.println(ColoresANSI.RED + "No tienes la Espada oxidada en el inventario para realizar el reemplazo." + ColoresANSI.RESET);
            }
        } else {
            System.out.println(ColoresANSI.RED + "No tienes suficientes monedas." + ColoresANSI.RESET);
        }
        return new int[] { monedas, ataqueHeroe };
    }

    private static int[] comprarEscudoReforzado(int monedas, int defensaHeroe, String[] inventario) {
        boolean tieneEscudoReforzado = buscarIndice(inventario, "Escudo reforzado") != -1;

        if (tieneEscudoReforzado) {
            System.out.println(ColoresANSI.YELLOW + "Ya posees el Escudo reforzado. No puedes comprarlo de nuevo." + ColoresANSI.RESET);
        } else if (monedas >= 45) {
            int posEscudo = buscarIndice(inventario, "Escudo de madera");
            if (posEscudo != -1) {
                monedas -= 45;
                defensaHeroe += 2;
                inventario[posEscudo] = "Escudo reforzado";
                System.out.println(ColoresANSI.GREEN + "¡Compraste el Escudo reforzado! Tu defensa aumenta permanentemente." + ColoresANSI.RESET);
            } else {
                System.out.println(ColoresANSI.RED + "No tienes el Escudo de madera en el inventario para realizar el reemplazo." + ColoresANSI.RESET);
            }
        } else {
            System.out.println(ColoresANSI.RED + "No tienes suficientes monedas." + ColoresANSI.RESET);
        }
        return new int[] { monedas, defensaHeroe };
    }

    private static boolean salirJuego(String nombreHeroe) {
        System.out.println("Gracias por jugar, " + nombreHeroe + ". Tu aventura termina aqui por hoy.");
        return false;
    }
}