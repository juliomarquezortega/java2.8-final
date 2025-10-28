package MárquezOrtegaJulio2_8;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

		String nombre;
		String apellidos;
		int edad = 0;
		int rutasRealizadas;
		double distanciaultima;
		double distanciaTotal = 0;
		double mediaDistancia = 0;
		double distancia;
		String ciudad;
		double maxDistancia = 0;
		String ciudadMax= "";
		
		System.out.println("Dime tu nombre");
		nombre = scanner.next();
		scanner.nextLine();
		System.out.println("Dime los apellidos");
		apellidos = scanner.nextLine();
		
		do {
			System.out.println("Dime su edad");
			edad = scanner.nextInt();
			if(edad < 17 || edad > 45) {
				System.out.println("Esa edad no es correcta");
			}
		}while(edad < 17 || edad > 45); //para repetir lo de poner la edad hasta que sea correcta
		
		System.out.println("Número de rutas hechas");
		rutasRealizadas = scanner.nextInt();
		System.out.println("Distancia de la ultima ruta realizada");
		distanciaultima = scanner.nextDouble();
		
		for(int escritos = 1;escritos <= 5;escritos++) {
			System.out.println("Dime la distancia");
			distancia = scanner.nextDouble();
			scanner.nextLine();
			System.out.println("Dime en que ciudad");
			ciudad = scanner.nextLine();
			
			distanciaTotal = distanciaTotal + escritos;
			mediaDistancia = distanciaTotal / 5;
			
			if (distancia > maxDistancia) {
				maxDistancia = distancia;
				ciudadMax = ciudad;
				
				
			}
			
			
		}
		System.out.println("Nombre:" + nombre);
		System.out.println("Edad:" + edad);
		System.out.println("Número de rutas realizadas" + rutasRealizadas);
		System.out.println("Media de distancia" + mediaDistancia);
		System.out.println("Distancia mas larga entre las 5 rutas:" + maxDistancia);
		System.out.println("Ciudad con la distancia mas larga " + ciudadMax);
	}
}
