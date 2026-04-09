package ejercicioFactory;

public class EmailNotificacion implements Notificacion{
	
	public void enviar(String mensaje) {
		System.out.printf("Email: %s",mensaje);
	}
}
