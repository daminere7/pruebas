package TEMA5;

public class Coche {

	
	private double cilindrada;
	
	double getCilindrada() {
		return cilindrada;
	}
	void setCilindrada(double cilindrada) {
		this.cilindrada = cilindrada;
	}
	public Coche(double cilindrada) {
		this.cilindrada=cilindrada;
	}
	 Coche() {
		cilindrada=100;
	}
	
	public static void main(String[] args) {
		Coche cocheNuevo=new Coche();
		System.out.println(cocheNuevo.cilindrada);

	}

}
