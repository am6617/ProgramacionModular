package relacion5;


import java.util.Scanner;

public class Ejercicio5AM {
	private static Scanner teclado = new Scanner(System.in);
    public static void main(String[] args) {

        

        System.out.print("Introduce frase: ");
        String frase = teclado.nextLine();

        System.out.print("Palabra escondida: ");
        String palabra = teclado.nextLine();

        if (buscarPalabra(frase, palabra)) {
            System.out.println("Encontrada");
        } else {
            System.out.println("No se encuentra");
        }


	}

    private static boolean buscarPalabra(String frase, String palabra) {

        int posicion = 0;

        for (int i = 0; i < frase.length(); i++) {

            if (frase.charAt(i) == palabra.charAt(posicion)) {
                posicion++;
            }

            if (posicion == palabra.length()) {
                return true;
            }
        }

        return false;
    }
}
