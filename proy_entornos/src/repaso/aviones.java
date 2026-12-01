package repaso;

import java.util.Scanner;

public class aviones {

	
	
	
	public static void main(String[] args) {
		Scanner entrada= new Scanner (System.in);
		int categorias;
		boolean opc;
		System.out.println("Introduce numero de categorias:");
		categorias=tipoCategoria(entrada);
		System.out.println(categorias);
		opc=pedirTipo(entrada);
		System.out.println(opc);
	}
	
	
	public static int tipoCategoria (Scanner entrada) {
		System.out.println("El avion es de  pasajeros(false) o mercancias(true)");
		try {
			opcion=entrada.nextBoolean();
		}catch (Exception e) {
			entrada.nextLine();
			System.out.println("Valor no valido");
			return pedirTipo(entrada);
		}
		return opcion;
	}

	
	
	
	
	public static boolean pedirTipo (Scanner entrada) {
		boolean opcion;
		System.out.println("El avion es de  pasajeros(false) o mercancias(true)");
		try {
			opcion=entrada.nextBoolean();
		}catch (Exception e) {
			entrada.nextLine();
			System.out.println("Valor no valido");
			return pedirTipo(entrada);
		}
		return opcion;
	}

}
