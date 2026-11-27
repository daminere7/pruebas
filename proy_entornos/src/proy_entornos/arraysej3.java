package proy_entornos;

import java.util.Arrays;

public class arraysej3 {

	public static int[][] calcularMaxMin(int[][] matriz) {
		int[][] resultado = new int[matriz.length][2];
		for (int i = 0; i < matriz.length; i++) {
			int max = Integer.MIN_VALUE;
			int min = Integer.MAX_VALUE;
			for (int j = 0; j < matriz[i].length; j++) {
				if (max < matriz[i][j]) {
					max = matriz[i][j];
				}
				if (min > matriz[i][j]) {
					min = matriz[i][j];
				}
			}
			resultado[i][0] = min;
			resultado[i][1] = max;
		}
		return resultado;
	}

	public static void main(String[] args) {
		int[][] matriz = { { 6, 5, -3, 1 }, { 0, 10, -13, 5 } };
		int[][] resultado = calcularMaxMin(matriz);
		System.out.println(Arrays.deepToString(resultado));
	}

}