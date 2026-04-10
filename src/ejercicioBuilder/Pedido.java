package ejercicioBuilder;

public class Pedido {
	private String cliente;
	private String direccion;
	private String telefono;
	private String email;
	private String observaciones;
	
	private Pedido (Builder builder) {
		cliente = builder.cliente;
		direccion = builder.direccion;
		telefono = builder.telefono;
		email = builder.email;
		observaciones = builder.observaciones;
	}
	
	public static class Builder {
		private String cliente;
		private String direccion;
		private String telefono;
		private String email;
		private String observaciones;
		
		public Builder(String cliente, String direccion) {
			this.cliente = cliente;
			this.direccion = direccion;
		}
		
		public Builder setTelefono(String telefono) {
			this.telefono = telefono;
			return this;
		}
		
		public Builder setEmail(String email) {
			this.email = email;
			return this;
		}
		
		public Builder setObservaciones(String observaciones) {
			this.observaciones = observaciones;
			return this;
		}
		
		public Pedido build() {
			return new Pedido(this);
		}		
		
	}
	
	@Override
	public String toString() {
		return String.format("Pedido de: %s \n\tDirección: %s \n\tTeléfono: %s \n\tEmail: %s \n\tObservaciones: %s\n",
				cliente,
				direccion,
				telefono!=null?telefono:"No añadido",
				email!=null?email:"No añadido",
				observaciones!=null?observaciones:"No añadido");
	}

	
}
