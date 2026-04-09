package ejercicioFactory;

public class PushNotification implements Notificacion{

	public void enviar(String mensaje) {
		System.out.println("Push");
	}
}
