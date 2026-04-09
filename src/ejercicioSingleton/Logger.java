package ejercicioSingleton;

import java.util.ArrayList;
import java.util.List;

public class Logger {

	private static Logger instance;
	private List<String> log = new ArrayList<>();
	
	private Logger() {}
	
	public static Logger getInstance() {
		if (instance == null) {
			instance = new Logger();
		}
		return instance;
	}

	public List<String> getLog() {
		return log;
	}

	public void registrar(String mensaje) {
		log.add(mensaje);
	}
	
	public void mostrarLogs() {
		for(String l : log) {
			System.out.printf("[INFO] %s\n",l);
		}
		
	}
	
}
