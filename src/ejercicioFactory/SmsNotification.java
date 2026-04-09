package ejercicioFactory;

public class SmsNotification implements Notificacion{
	
	public void enviar(String mensaje) {
		System.out.printf("SMS: %s",mensaje);
	}
}
