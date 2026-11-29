package relacion5;


import java.util.Scanner;

public class Ejercicio8AM {
	private static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {

        
        System.out.print("Introduce una frase: ");
        String frase = teclado.nextLine();

        System.out.println(ordenarLetras(frase));

    }

    private static String ordenarLetras(String frase) {

        String consonantes = "";
        String vocales = "";

        for (int i = 0; i < frase.length(); i++) {

            char letra = frase.charAt(i);

            if (letra == ' ') {
                continue;
            }

            if (letra == 'a' || letra == 'e' || letra == 'i'
                    || letra == 'o' || letra == 'u') {

                vocales = vocales + letra;

            } else {

                consonantes = consonantes + letra;
            }
        }

        return consonantes + vocales;
    }
}
