package ejercicioFactory;

import java.util.Scanner;

public class Main {

	public void show() {
		Scanner sc = new Scanner(System.in);
		NotificacionFactory factory = new NotificacionFactory();
		Notificacion notificacion;
		String input;
		TipoNotificacion tipo;
		boolean valid = false;
		
		do {
			
			System.out.println("Escribe el tipo de notificación que desea enviar: (Email, SMS, Push)");
			input = sc.nextLine().toUpperCase().trim();
			
			try {
				
				tipo = TipoNotificacion.valueOf(input);
				notificacion = factory.crearNotificacion(tipo);
				notificacion.enviar("Hola");
				valid = true;
				
			}catch (IllegalArgumentException e) {
				
				System.err.println("Tipo de notificación no válida");
				
			}
		}while(!valid);
		
	}
	
	public static void main(String[] args) {
		new Main().show();

	}

}
