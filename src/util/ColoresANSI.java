package util;

public class ColoresANSI {
    // --- CONSTANTES DE COLORES ANSI ---
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_PURPLE = "\u001B[35m";

    // --- MÉTODO PARA MOSTRAR DIBUJOS ASCII SEGÚN EL ENEMIGO ---
    public static void mostrarAsciiEnemigo(String enemigo) {
        switch (enemigo) {
            case "Duende":
                System.out.println(ColoresANSI.ANSI_GREEN + " ,---." + ColoresANSI.ANSI_RESET);
                System.out.println(ColoresANSI.ANSI_GREEN + "/,---.\\" + ColoresANSI.ANSI_RESET);
                System.out.println(ColoresANSI.ANSI_GREEN + "| \\_/ |" + ColoresANSI.ANSI_RESET);
                System.out.println(ColoresANSI.ANSI_GREEN + "\\_____/ " + ColoresANSI.ANSI_RESET);
                break;
            case "Lobo Salvaje":
                System.out.println(ColoresANSI.ANSI_YELLOW + "  /\\_/\\  " + ColoresANSI.ANSI_RESET);
                System.out.println(ColoresANSI.ANSI_YELLOW + " ( o.o ) " + ColoresANSI.ANSI_RESET);
                System.out.println(ColoresANSI.ANSI_YELLOW + "  > ^ <  " + ColoresANSI.ANSI_RESET);
                break;
            case "Esqueleto":
                System.out.println(ColoresANSI.ANSI_CYAN + "   [oo]  " + ColoresANSI.ANSI_RESET);
                System.out.println(ColoresANSI.ANSI_CYAN + "  / || \\ " + ColoresANSI.ANSI_RESET);
                System.out.println(ColoresANSI.ANSI_CYAN + "   /  \\  " + ColoresANSI.ANSI_RESET);
                break;
            case "Orco":
                System.out.println(ColoresANSI.ANSI_PURPLE + "  .---.  " + ColoresANSI.ANSI_RESET);
                System.out.println(ColoresANSI.ANSI_PURPLE + " / > < \\ " + ColoresANSI.ANSI_RESET);
                System.out.println(ColoresANSI.ANSI_PURPLE + " \\ vv  / " + ColoresANSI.ANSI_RESET);
                break;
            case "EL SEÑOR DE LAS SOMBRAS (BOSS FINAL)":
               System.out.println(ColoresANSI.ANSI_RED + "         ,     .");
                System.out.println("        /(     )\\               A");
                System.out.println("   .--.( `.___.' ).--.         /_\\\\");
                System.out.println("   `._ `%_&%#%$_ ' _.'     /| <___> |\\");
                System.out.println("     `|(@\\*%%/@)|'         / (  |L|  ) \\");
                System.out.println("      |  |%%#|   |         J d8bo|=|od8b L");
                System.out.println("       \\ \\$#%/ /         | 8888|=|8888 |");
                System.out.println("        |\\|%%#|/|         J Y8P\"|=\\" + "\"Y8P F");
                System.out.println("        | (. .)%|          \\ (  |L|  ) /");
                System.out.println("   ___.'  `-'  `.___       \\|  |L|  |/");
                System.out.println(" .'#*#`-        -'$#*`.        / )|");
                System.out.println("/#%^#%*_ *%^%_  #   %$%\\     .J (__)");
                System.out.println("#&  . %%%#% ###%*.   *%\\\\.-'&# (__)");
                System.out.println("%*  J %.%#_|_#$.\\J* \\ %'#%*^  (__)" + ColoresANSI.ANSI_RESET);
                break;
        }
    }
}
