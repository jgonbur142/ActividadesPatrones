package ejercicioFactory;

public class NotificacionFactory{
	TipoNotificacion tipoNotificacion;
	
	Notificacion crearNotificacion(TipoNotificacion tipo) {
		
		if (tipo.toString().trim().toLowerCase() == "email") {
			return new EmailNotificacion();
		}else if (tipo.toString().trim().toLowerCase() == "push") {
			return new PushNotification();
		}else{// (tipo.toString().trim().toLowerCase() == "sms") {
			return new SmsNotification();
		}
	}
}
