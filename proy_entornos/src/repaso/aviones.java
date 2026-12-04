package repaso;

import java.util.Scanner;

public class aviones {

	public static Object[][] cargaAvion(Scanner sc){
		System.out.println("Introduce un numero de categorias: ");
		boolean control= false;
		int categorias=0;
		do {
			try {
				categorias=sc.nextInt();
				if(categorias>=0) {
					control=true;
				}else {
					System.out.println("Introduce un numero positivo:");
				}
			}catch(Exception ex) {
				System.out.println("Introduce un numero: ");
			}finally {
				sc.nextLine();
			}
		}while(!control);
		Object[][] avion=new Object[categorias][];
		for(int i=0;i<avion.length;i++) {
			Object[] ob= new Object[2];
			
		}
		return avion;
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Object[][] avion=cargaAvion(sc);
	}
	
	

}
