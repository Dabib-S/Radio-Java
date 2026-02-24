package Tarea;

public class Radio {
	
	Placa objPlaca;
	
	String encender;
	String apagar;
	double cambiarDial;
	String subirVolumen;
	String bajarVolumen;
	
	public Radio (String encender, String apagar, double cambiarDial, String subirVolumen, String bajarVolumen) {
		
		
		this.encender = encender;
		this.apagar = apagar;
		this.cambiarDial = cambiarDial;
		this.subirVolumen = subirVolumen;
		this.bajarVolumen = bajarVolumen;
		
	}
	
	public void setEncender(String encender) {
		this.encender = encender;
	}
	public void setApagar(String apagar) {
		this.apagar = apagar;
	}
	public void setCambiarDial(double cambiarDial) {
		this.cambiarDial = cambiarDial;
	}
	public void setSubirVolumen(String subirVolumen) {
		this.subirVolumen = subirVolumen;
	}
	public void setBajarVolumen(String bajarVolumen) {
		this.bajarVolumen = bajarVolumen;
	}
	
	//Metodos get
	
	public String getEncender() {
		return this.encender;
	}
	
	public String getApagar() {
		return this.apagar;
	}
	
	public double getCambiarDial() {
		return this.cambiarDial;
	}
	
	public String getSubirVolumen() {
		return this.subirVolumen;
	}
	public String getBajarVolumen() {
		return this.bajarVolumen;
	}
	
	
	// METODOS
	
	
	public void encenderRadio() {
		System.out.println(objPlaca.getEncender());
	}
	public void apagarRadio() {
		System.out.println(objPlaca.getApagar());
	}
	
	public void subirElVolumen() {
		System.out.println(objPlaca.getSubirVolumen());
	}
	
	public void bajarElVolumen() {
		System.out.println(objPlaca.getBajarVolumen());
	}
	
	public void cambiarDial() {
		System.out.println("Que emisora desea escuchar : ");
	}
	
	public void saberVolumen() {
		System.out.print(objPlaca.getVolumen());
	}

}
