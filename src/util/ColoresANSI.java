package util;

public class ColoresANSI {
    // --- CONSTANTES DE COLORES ANSI ---
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String PURPLE = "\u001B[35m";

    // --- MÉTODO PARA MOSTRAR DIBUJOS ASCII SEGÚN EL ENEMIGO ---
    public static void mostrarAsciiEnemigo(String enemigo) {
        switch (enemigo) {
            case "Duende":
                System.out.println(ColoresANSI.GREEN + " ,---." + ColoresANSI.RESET);
                System.out.println(ColoresANSI.GREEN + "/,---.\\" + ColoresANSI.RESET);
                System.out.println(ColoresANSI.GREEN + "| \\_/ |" + ColoresANSI.RESET);
                System.out.println(ColoresANSI.GREEN + "\\_____/ " + ColoresANSI.RESET);
                break;
            case "Lobo Salvaje":
                System.out.println(ColoresANSI.YELLOW + "  /\\_/\\  " + ColoresANSI.RESET);
                System.out.println(ColoresANSI.YELLOW + " ( o.o ) " + ColoresANSI.RESET);
                System.out.println(ColoresANSI.YELLOW + "  > ^ <  " + ColoresANSI.RESET);
                break;
            case "Esqueleto":
                System.out.println(ColoresANSI.CYAN + "   [oo]  " + ColoresANSI.RESET);
                System.out.println(ColoresANSI.CYAN + "  / || \\ " + ColoresANSI.RESET);
                System.out.println(ColoresANSI.CYAN + "   /  \\  " + ColoresANSI.RESET);
                break;
            case "Orco":
                System.out.println(ColoresANSI.PURPLE + "  .---.  " + ColoresANSI.RESET);
                System.out.println(ColoresANSI.PURPLE + " / > < \\ " + ColoresANSI.RESET);
                System.out.println(ColoresANSI.PURPLE + " \\ vv  / " + ColoresANSI.RESET);
                break;
            case "EL SEÑOR DE LAS SOMBRAS (BOSS FINAL)":
               System.out.println(ColoresANSI.RED + "         ,     .");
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
                System.out.println("%*  J %.%#_|_#$.\\J* \\ %'#%*^  (__)" + ColoresANSI.RESET);
                break;
        }
    }
}
