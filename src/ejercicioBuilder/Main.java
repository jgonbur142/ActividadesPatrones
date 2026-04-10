package ejercicioBuilder;

public class Main {

	public void show() {
		Pedido basico = new Pedido.Builder("Juan","Calle Real 5").build();
		Pedido completo = new Pedido.Builder("Juan", "Calle Real 5")
				.setTelefono("123456789")
				.setEmail("juan@email.com")
				.setObservaciones("Empleado del mes")
				.build();
		
		System.out.println(basico);
		System.out.println(completo);
	}
	
	public static void main(String[] args) {
		new Main().show();
	}

}
