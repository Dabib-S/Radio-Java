package Tarea;

import java.util.Scanner;

public class UsoRadio {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Radio objRadio = new Radio(null, null, 0, null, null);
		
		Scanner sc = new Scanner (System.in);
		int opcion = 0;
		
		do {
			System.out.println("<-----MENU DE RADIO----->");
			System.out.println("  ");
			System.out.println("1. ENCENDER RADIO.");
			System.out.println("2. APAGAR RADIO. ");
			System.out.println("3. CAMBIAR EMISORA.");
			System.out.println("4. SUBIR VOLUMEN. ");
			System.out.println("5. BAJAR VOLUMEN.  ");
			System.out.println("6. SALIR.  ");
			System.out.println("  ");
			System.out.println("Seleccione una opcion.");
			
			opcion = sc.nextInt();
			
			switch (opcion) {
			
			case 1:
				System.out.println(objRadio.getEncender());
				break;
			
			case 2:
				System.out.println(objRadio.getApagar());
				break;
				
			case 3:
				System.out.println(objRadio.getCambiarDial());
				break;
			
			case 4:
				System.out.println(objRadio.getSubirVolumen());
				break;
				
			case 5:
				System.out.println(objRadio.getBajarVolumen());
				break;
				
			default: 
				System.out.println("Opcion invalida.");
			
			}
			
		} while (opcion != 6);
		
		sc.close();	
		}
}



