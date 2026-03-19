package actividad4_lafuente;

public class main {

	public static void main(String[] args) {
		clienteL cliente1 = new clienteL ();
		
		cliente1.setDNI(482752736);
		cliente1.setNombre("Pieter");
		cliente1.setApellido("Coca");
		cliente1.setTelefono("1125673927");
		cliente1.setMail("PeterSUBE@gmail.com");
		cliente1.setDireccion("Janer");
		cliente1.setLocalidad("CABA");
		cliente1.setCodigoPostal("665");
		cliente1.setClaveSeguridad(8912);
		cliente1.setClaseCliente('B');
		cliente1.setTipoTarjeta("MASTER");
		cliente1.setNumeroTarjeta(6721-9729);
		cliente1.setSaldoEnCuenta(50000);
		cliente1.setDeudaTarjeta(20000);
		
		cliente1.mostrarResumen();
		
		cliente1.cobranza();
		
		cliente1.liquidacion();
		cliente1.intereses();
		
		cliente1.mostrarResumen();
	}

}
