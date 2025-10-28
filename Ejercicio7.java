/*
 * Nombre:Julio
 * Descripcion:Se debe que realizar un juego de adivinanza,el programa calcula un número aleatorio entre 0 y 50 y eso sera el número correcto,ademas,cada vez que el usuario se equivoca debe que salir por pantalla si el número es mayor o menor que el correcto
 * 
 * Fecha:24/10/2025
 */
package MárquezOrtegaJulio2_8;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

		int numSecreto;
		int num;
		numSecreto = (int)(Math.random()*51);
		System.out.println("Debes que adivinar un número que esta entre el 0 y 50");
		do {
			System.out.println("Dime un número");
			num = scanner.nextInt();
			if(num < numSecreto) {
				System.out.println("El número que pusiste es menor que el número secreto");
			}else {
				if (num > numSecreto) {
					System.out.println("El número que pusiste es mayor que el número secreto");
					
				}else {
					if (num == numSecreto) {
						System.out.println("Adivinaste el número secreto");
					}
				}
			}
		}while(num != numSecreto);
	}

}
