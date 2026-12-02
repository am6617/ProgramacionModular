package relacion5v2;
import java.util.Scanner;
public class Ejercicio1V2 {
	private static Scanner teclado = new Scanner(System.in);
	public static void main(String[] args) {
		String cadena;
		char caracter;
		System.out.println("Introduce la cadena:");
		cadena = teclado.nextLine();
		System.out.println("Introduce el caracter:");
		caracter = teclado.nextLine().charAt(0);
		contarCaracteres(cadena,caracter);
		
	}
	public static  int contarCaracteres (String cadena, char caracter) {
		int contador= 0;
		cadena = cadena.toLowerCase();
		caracter = Character.toLowerCase(caracter);
		for (int i = 0; i < cadena.length(); i++) {
			if (cadena.charAt(i) == caracter) {
				contador++;
			}
		}
		return contador;
	}
}