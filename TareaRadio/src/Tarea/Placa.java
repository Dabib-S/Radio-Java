package Tarea;

public class Placa {

	String encender;
	String apagar;
	String bajaVolumen;
	String subeVolumen;
	double volumen = 0;
	
	//Constructor 
	
	public Placa (String on, String off, String down, String up, int volumen) {
		
		this.encender = on;
		this.apagar = off;
		this.bajaVolumen = down;
		this.subeVolumen = up;
		this.volumen = volumen;
		
	}
	
	//Metodo set
	
	public void setEncender (String on) {
		this.encender = on;
	}
	public void setApagar (String off) {
		this.encender = off;
	}
	public void setBajarVolumen (String down) {
		this.bajaVolumen = down;
	}
	public void setSubirVolumen (String up) {
		this.subeVolumen = up;
	}
	public void setVolumen (double volumen) {
		this.volumen = volumen;
	}
	
	//Metodo get
	
	public String getEncender () {
		return this.encender;
	}
	public String getApagar () {
		return this.apagar;
	}
	public String getBajarVolumen () {
		return this.bajaVolumen;
	}
	public String getSubirVolumen () {
		return this.subeVolumen;
	}
	public double getVolumen() {
		return this.volumen;
	}
	
	
	public void encender () {
		System.out.println("Activando corriente ... RADIO ENCENDIDA");
	}
	public void apagar () {
		System.out.println("Desactivando corriente ... RADIO APAGADA");
	}
	public void bajaVolumen() {
		volumen = volumen - 1;
		System.out.println("Bajo 1 de volumen . ");
	}
	public void subeVolumen() {
		volumen = volumen + 1;
		System.out.println("Subio 1 de volumen .");
	}
	
	public void nivelVolumen() {
		System.out.println("El nivel de volumen es :" + volumen);
	}
	
	
	
	
}
