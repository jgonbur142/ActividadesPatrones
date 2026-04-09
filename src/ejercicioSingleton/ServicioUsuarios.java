package ejercicioSingleton;

public class ServicioUsuarios {

	Logger log = Logger.getInstance();
	
	public void registrarMensajes() {
		log.registrar("Pedido creado");
		log.registrar("Pedido enviado");
	}
}
