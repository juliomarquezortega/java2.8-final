/*
 * Nombre:Julio
 * Fecha:24/10/2025
 * Descripción:El usuario pone números y se debe que mostrar su cuadrado,se debe que repetir el proceso hasta que ponga números negativos
 */
package MárquezOrtegaJulio2_8;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		int numCuadrado;
		int num = 0;
		
		
		while (num >= 0) {
			System.out.println("Dime un número ");
			num = scanner.nextInt();
			if (num<= 0) {
				System.out.println("No se puede");
			} else {
				numCuadrado = num * num;
				
				
				System.out.println("El número al cuadrado es " + numCuadrado);	
			}
			
			
		}
	}

}
