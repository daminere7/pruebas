package repaso;


import java.util.Arrays;
import java.util.Scanner;

public class Avion {

	public static int pedirNumero(Scanner sc, String mensaje, String mensajeError) {
		int numero = 0;
		boolean correcto = false;
		do {
			try {
				System.out.print(mensaje + " ");
				numero = sc.nextInt();
				correcto = true;
			} catch (Exception ex) {
				System.out.println(mensajeError);
			} finally {
				if (sc.hasNextLine()) {
					sc.nextLine();
				}
			}
		} while (!correcto);
		return numero;
	}

	public static Object[][] cargarAvion() {
		Scanner sc = new Scanner(System.in);
		int numeroCategorias = 0;
		do {
			numeroCategorias = pedirNumero(sc, "Introduzca el número de categorias (mayor que 0)",
					"No ha introducido un numero");
		} while (numeroCategorias <= 0);

		Object[][] avion = new Object[numeroCategorias][];

		for (int i = 0; i < avion.length; i++) {
			Object[] lineaCarga = new Object[2];
			int tipoCarga = 0;
			do {
				tipoCarga = pedirNumero(sc, "Introduzca tipo de carga (0 pasajero, 1 mercancias)",
						"No ha introducido un valor valido");
			} while (tipoCarga < 0 || tipoCarga > 1);
			lineaCarga[0] = (tipoCarga == 1);
			System.out.print("Introduzca el nombre de la categoría: ");
			String nombre = sc.nextLine();
			lineaCarga[1] = nombre;
			int numeroActual = 0;
			int numeroAnterior = 0;
			int numeroMaximo = 1000;
			if (tipoCarga == 1) {
				numeroActual = 299;
				numeroAnterior = 299;
				numeroMaximo = 500;
			}

			do {
				numeroActual = pedirNumero(sc,
						"Introduzca un valor comprendido entre " + (numeroAnterior + 1) + " y " + numeroMaximo + ")",
						"No ha introducido un valor");
				if ((numeroActual <= numeroMaximo) && (numeroActual > numeroAnterior)) {
					numeroAnterior = numeroActual;
					lineaCarga = Arrays.copyOf(lineaCarga, lineaCarga.length + 1);
					lineaCarga[lineaCarga.length - 1] = numeroActual;
					System.out.println("Almacenado");
				} else if (numeroActual!=0){
					System.out.println("Número no valido");
				}
			} while (!(numeroActual==0|| numeroActual == numeroMaximo));
			avion[i] = lineaCarga;
		}

		sc.close();
		return avion;
	}

	public static void mostrarAvion(Object[][] avion) {
		System.out.println("*******************************************");
		System.out.println("**********CARGA AVION**********************");
		for (int i = 0; i < avion.length; i++) {
			System.out.println(Arrays.toString(avion[i]));
		}
		System.out.println("*******************************************");
	}

	public static void ordenarArray(Object[] arrayOrdenar) {
		for (int i = 0; i < arrayOrdenar.length - 1; i++) {
			for (int j = i + 1; j < arrayOrdenar.length; j++) {
				if ((int)arrayOrdenar[j] < (int)arrayOrdenar[i]) {
                    Object a=arrayOrdenar[i];       
                    arrayOrdenar[i]=arrayOrdenar[j];
                    arrayOrdenar[j]=a;
				}
			}
		}
	}
	
	public static Object[][] avionOrdenado(Object[][] avion) {
		int numeroTotalPasajeros = 0;
		int numeroTotalMercancia = 0;
		for (int i = 0; i < avion.length; i++) {
			if ((boolean) avion[i][0]) {
				numeroTotalMercancia += avion[i].length - 2;
			} else {
				numeroTotalPasajeros += avion[i].length - 2;
			}
		}
		Object[] arrayPasajeros = new Object[numeroTotalPasajeros];
		Object[] arrayMercancias = new Object[numeroTotalMercancia];
		int indiceMercancias = 0;
		int indicePasajeros = 0;

		for (int i = 0; i < avion.length; i++) {
			for (int j = 2; j < avion[i].length; j++) {
				if ((boolean) avion[i][0]) {
					arrayMercancias[indiceMercancias++] = avion[i][j];
				} else {
					arrayPasajeros[indicePasajeros++] = avion[i][j];
				}
			}
		}
		ordenarArray(arrayPasajeros);
		ordenarArray(arrayMercancias);
		Object[][] avionNuevo = {arrayPasajeros, arrayMercancias };
		return avionNuevo;
	}

	public static void main(String[] args) {
		Object[][] avion = cargarAvion();
		mostrarAvion(avion);
		Object[][] avionOrdenado= avionOrdenado(avion);
		mostrarAvion(avionOrdenado);

	}

}
