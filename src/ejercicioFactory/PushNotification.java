package ejercicioFactory;

public class PushNotification implements Notificacion{

	public void enviar(String mensaje) {
		System.out.printf("Push: %s",mensaje);
	}
}
