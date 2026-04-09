package ejercicioSingleton;

public class ServicioPedidos {

	Logger log = Logger.getInstance();
	
	public void registrarMensajes() {
		log.registrar("Usuario creado");
		log.registrar("Usuario eliminado");
	}
}
