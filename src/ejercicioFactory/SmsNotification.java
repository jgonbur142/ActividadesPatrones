package ejercicioFactory;

public class SmsNotification implements Notificacion{
	
	public void enviar(String mensaje) {
		System.out.println("SMS");
	}
}
