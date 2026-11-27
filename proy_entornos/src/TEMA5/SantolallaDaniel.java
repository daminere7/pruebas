package TEMA5;

import java.util.Scanner;

/**
 * Examen Práctico de Programación en Java: Elecciones Autonómicas 29N Comunidad
 * Autónoma de Comercio
 *
 * RESTRICCIONES: - Prohibido el uso de colecciones dinámicas (ArrayList,
 * HashMap, etc.). - Uso obligatorio de matrices de tipo Object[][] y casting
 * explícito.
 */
public class SantolallaDaniel {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// Datos predefinidos de localidades y censo (se pasan como parámetro al Ej. 2 y
		// Ej. 3)
		Object[][] localidades = { { "Logroño", 3500 }, { "Nájera", 1000 }, { "Ezcaray", 100 },
				{ "Canales de la Sierra", 10 } };

		// -------------------------------------------------------------------------
		// EJERCICIO 1: Registro de candidaturas
		// -------------------------------------------------------------------------
		System.out.println("=== FASE 1: REGISTRO DE CANDIDATURAS ===");
		Object[][] partidos = registrarPartidos(sc);

		/*
		 * SUGERENCIA PARA PRUEBAS: Si quieres probar las fases 2, 3 y 4 antes de
		 * terminar el Ejercicio 1, comenta la línea anterior y descomenta el siguiente
		 * bloque:
		 *
		 * Object[][] partidos = { {"Amigos Marinos", 150}, {"Pandilla de la FE", 50},
		 * {"Apasionados del GTA", 300}, {"Cumplidores de las Normas", 10} };
		 */

		// -------------------------------------------------------------------------
		// EJERCICIO 2: Constitución de mesas electorales
		// -------------------------------------------------------------------------
		System.out.println("\n=== FASE 2: CONSTITUCIÓN DE MESAS ELECTORALES ===");
		int[][][] mesasElectorales = crearMesasElectorales(partidos, localidades);

		// -------------------------------------------------------------------------
		// EJERCICIO 3: Jornada electoral, auditoría y escrutinio
		// -------------------------------------------------------------------------
		System.out.println("\n=== FASE 3: JORNADA ELECTORAL Y ESCRUTINIO ===");
		realizarVotaciones(mesasElectorales, partidos, localidades);
		int[] recuentoGlobal = auditarYContabilizar(mesasElectorales, partidos, localidades);

		// -------------------------------------------------------------------------
		// EJERCICIO 4: Reparto de escaños (Sistema INDRIqeta)
		// -------------------------------------------------------------------------
		System.out.println("\n=== FASE 4: REPARTO DE ESCAÑOS (INDRIqeta) ===");
		int escanosARepartir = 6;
		Object[][] resultadosFinales = calcularEscanos(recuentoGlobal, partidos, escanosARepartir);
		mostrarResultados(resultadosFinales);

		// -------------------------------------------------------------------------
		// EJERCICIO EXTRA (Opcional): Pactos de Gobierno
		// -------------------------------------------------------------------------
		System.out.println("\n=== EXTRA: POSIBLES PACTOS DE GOBIERNO ===");
		calcularPactosGobierno(resultadosFinales, escanosARepartir);

		sc.close();
	}

	/**
     * Ejercicio 1: Pide por teclado el nombre del partido y su índice (1 a 1000),
     * validando que no haya errores de entrada.
     *
     * @param sc Scanner para lectura por teclado
     * @return Matriz Object[][] de N filas y 2 columnas: [String nombre, Integer indice]
     */
    public static Object[][] registrarPartidos(Scanner sc) {
        // TODO: Implementar petición dinámica de partidos, validación de datos y redimensionado de Object[][]
        String [] p= {"Amigos Marineros", "Pandilla de la FE", "Apasionados del GTA", "Cumplidores de las Normas"};
        int [][] v= {{1},{1000}};
        boolean correcto=false;
        
        
       do {
    	   try {for(int i=0;i<p.length;i++) {
    		   System.out.println("Quieres otro partido[0/1]");
    		   int respuestas=sc.nextInt();
    		   if (respuestas==1) {
    			   System.out.println(p[i]);
    			   System.out.println(v[i+1]);
    		   }else {
    			  System.out.println("FINALIZADO");
    			  break;
    		   }
    		   
    	   }
    		   
    	   }catch(Exception e) {
    		   
    	   }finally {
    		   
    	   }
       }while(!correcto);
        return null;
    }

	/**
	 * Ejercicio 2: Crea la estructura tridimensional irregular de mesas
	 * electorales. 1 mesa por cada 1000 habitantes o fracción. Columnas de cada
	 * mesa: N partidos + Blanco + Nulo + Abstención (inicializadas a 0).
	 *
	 * @param partidos    Matriz Object[][] con los partidos registrados
	 * @param localidades Matriz Object[][] con [String municipio, Integer censo]
	 * @return Array tridimensional int[localidad][mesa][opcionVoto]
	 */
	public static int[][][] crearMesasElectorales(Object[][] partidos, Object[][] localidades) {
		// TODO: Calcular mesas por localidad e inicializar el array irregular int[][][]
		//int [][][] resultados = new int [localidades.length][][];
		//int mesas = localidades[i][1]/1000;
		//if ((localidades[i][1]%1000)!=0) mesas++ 
		//int [][] ciudadUrna=new int [nº mesas][partidos.length+3];
		//mesas [i]=ciudadUrna;
		
		
		return null;
	}

	/**
	 * Ejercicio 3A: Simula el voto individual de un ciudadano. Probabilidades: 75%
	 * partido (ponderado por índice), 10% blanco, 5% nulo, 10% no vota.
	 *
	 * @param partidos Matriz Object[][] con los partidos registrados
	 * @return Índice de la opción elegida (0..N-1 partido, N blanco, N+1 nulo, N+2
	 *         no vota)
	 */
	public static int simularVoto(Object[][] partidos) {
		// TODO: Implementar probabilidad (75/10/5/10) y selección ponderada por índice
		// de partido

		return -1;
	}

	/**
	 * Ejercicio 3B: Recorre localidades, mesas y electores llamando a simularVoto()
	 * y acumulando cada voto en la mesa correspondiente.
	 *
	 * @param mesas       Array tridimensional de urnas
	 * @param partidos    Matriz de partidos
	 * @param localidades Matriz de localidades y censo
	 */
	public static void realizarVotaciones(int[][][] mesas, Object[][] partidos, Object[][] localidades) {
		// TODO: Recorrer todas las mesas teniendo en cuenta el censo exacto de la
		// última mesa
	}

	/**
	 * Ejercicio 3C: En un único recorrido del array 3D, audita que la suma de votos
	 * de cada municipio coincide con su censo y acumula el total global por opción.
	 *
	 * @param mesas       Array tridimensional de urnas
	 * @param partidos    Matriz de partidos
	 * @param localidades Matriz de localidades y censo
	 * @return Array unidimensional int[] con el recuento total de cada opción
	 */
	public static int[] auditarYContabilizar(int[][][] mesas, Object[][] partidos, Object[][] localidades) {
		// TODO: Comprobar desviaciones por municipio y sumar votos globales en un solo
		// recorrido
		return null;
	}

	/**
	 * Ejercicio 4: Aplica la barrera del 2% sobre votos válidos y reparte los
	 * escaños dividiendo entre 2 los votos del partido ganador de cada ronda
	 * (Sistema INDRIqeta).
	 *
	 * @param recuentoGlobal Array con los votos totales de cada opción
	 * @param partidos       Matriz con los datos de los partidos
	 * @param totalEscanos   Número de escaños a repartir
	 * @return Matriz Object[][] con [String nombre, Integer votosIniciales, Integer
	 *         escanos]
	 */
	public static Object[][] calcularEscanos(int[] recuentoGlobal, Object[][] partidos, int totalEscanos) {
		// TODO: Filtrar corte del 2% (partidos + blancos) y aplicar reparto con
		// double[] / .clone()
		return null;
	}

	/**
	 * Método auxiliar para imprimir por pantalla la tabla final de escaños.
	 *
	 * @param resultados Matriz Object[][] devuelta por calcularEscanos
	 */
	public static void mostrarResultados(Object[][] resultados) {
		// TODO: Mostrar por consola el resumen de resultados
	}

	/**
	 * Ejercicio Extra: Calcula la mayoría absoluta y muestra las combinaciones de
	 * pactos posibles para gobernar.
	 *
	 * @param resultados   Matriz Object[][] con los escaños obtenidos por partido
	 * @param totalEscanos Número total de escaños repartidos
	 */
	public static void calcularPactosGobierno(Object[][] resultados, int totalEscanos) {
		// TODO (Opcional): Calcular mayoría absoluta y mostrar combinaciones de
		// gobierno
	}
}