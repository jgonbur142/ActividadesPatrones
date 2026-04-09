package ejercicioFactory;

public class NotificacionFactory{
	
	Notificacion crearNotificacion(TipoNotificacion tipo) {
		
		switch (tipo) {
		case EMAIL ->{
			return new EmailNotificacion();
		}
		case PUSH -> {
			return new PushNotification();
		}
		case SMS -> {
			return new SmsNotification();
		}
		default -> {
			return null;
		}
	}
	}
}
