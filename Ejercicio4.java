/*
 * Nombre:Julio
 * Fecha:20/10/2025
 * Descripción:Un programa con while en que el usuario metera números que se iran almacenando y si escribe 0 se mostrata por pantalla todos los números que puso antes el usuario y que muestre la suma tambien
 */
package MárquezOrtegaJulio2_8;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		int suma = 0;
		int num=1;
		int contador = 0;
	
		
		while(num != 0) {
			System.out.println("Dame un número");
			num = scanner.nextInt();
			contador = contador + 1;
			suma = suma + num;
			
			
		}System.out.println("La suma de tods los números es " + suma);
		System.out.println("Has puesto en total " + contador++ + " números");
	}

}
