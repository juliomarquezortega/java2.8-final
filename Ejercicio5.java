/*
 * Nombre:Julio
 * Descripción:El usuario pide 10 números,hay que hacer la media de los números positivos,de los negativos y cuantos ceros
 * Fecha:22/10/2025
 */
package MárquezOrtegaJulio2_8;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner scanner = new Scanner(System.in);

		
		int numNegativos = 0;
		int numPositivos = 0;
		int ceros = 0;
		double  mediaNegativa = 0;
		int num;
		int neg = 0;
		int suma = 0;
		double mediaPositivo = 0;
		
		
		
		for (int escritos = 1;escritos <= 10;escritos++) {
			System.out.println("Dime un numero ");
			num = scanner.nextInt();
			if (num == 0) {
				ceros = ceros+ 1;
				
			}else {
				if (num < 0) {//Para los negativos
					numNegativos++;
					neg = neg + num;
					
					 
					mediaNegativa =  neg/numNegativos   ;
				}else{
					if (num > 0) { //para los positivos
						numPositivos++;
						suma = suma + num;
						
						
						
						mediaPositivo = suma/numPositivos;
						
					}
				}
			}
		}
		System.out.println("Hay " + ceros + " ceros");
		System.out.println("La media de los números positivos es " + mediaPositivo);
		System.out.println("La media de los números negativos es " + mediaNegativa);
	}

}
