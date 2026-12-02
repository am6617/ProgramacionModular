package relacion5;
import java.util.Scanner;

public class Ejercicio1AM {
	private static Scanner teclado = new Scanner(System.in);
	public static void main(String[] args) {
		String palabra;
		char letra;
		System.out.println("Introduce la palabra:");
		palabra = teclado.nextLine();
		System.out.println("Introduce la letra que quieres contar");
		letra = teclado.nextLine().charAt(0);
		ContarLetras(palabra, letra);
		

	}
	private static int ContarLetras (String palabra, char letra) {
		int contador = 0;
		palabra = palabra.toLowerCase();
		letra = Character.toLowerCase(letra);
		for (int i = 0; i < palabra.length(); i++) {
			if (palabra.charAt(i) == letra) {
			    contador++;
			}
		}
		return contador;
	}
}
