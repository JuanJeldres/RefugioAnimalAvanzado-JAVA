package util;

import java.util.Scanner;

public class InputUtil {
    private static Scanner sc = new Scanner(System.in);

    public static int leerInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Número inválido");
            }
        }
    }

    public static String leerString() {
        while (true){
            try{
                /*String input = sc.nextLine();

                if(input == null || input.trim().isEmpty()) {
                    System.out.println("Texto inválido");
                    continue;
                }*/
                return sc.nextLine()/*input*/;
            } catch (Exception e) {
                System.out.println("Error al leer texto");
            }
        }
    }

}
