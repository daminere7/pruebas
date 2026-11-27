package proy_entornos;

import java.util.Arrays;

public class arraysej4 {

	public static void generarMatriz(int[][] matriz) {
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
		}
	}

	public static int[][] invertida(int[][] matriz) {
		int[][] resultado = new int[matriz[0].length][matriz.length];
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				resultado[i][j] = matriz[j][i];
			}
		}
		return resultado;
	}

	public static void main(String[] args) {
		int[][] matriz = { { 1, 2, 3 }, { 6, 7, 8 } };
		System.out.println("Matriz original: ");
		generarMatriz(matriz);
		System.out.println("Matriz invertida: ");
		invertida(matriz);
	}

}