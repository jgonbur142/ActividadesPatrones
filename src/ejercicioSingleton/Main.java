package ejercicioSingleton;

public class Main {

	public void show() {
		Logger log = Logger.getInstance();
		ServicioPedidos sPedido = new ServicioPedidos();
		ServicioUsuarios sUsuario = new ServicioUsuarios();
		
		sPedido.registrarMensajes();
		sUsuario.registrarMensajes();
		log.mostrarLogs();
	}
	
	public static void main(String[] args) {
		new Main().show();
	}

}
