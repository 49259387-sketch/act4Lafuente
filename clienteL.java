package actividad4_lafuente;

public class clienteL {
	//Atributos:
	int DNI;
	String nombre;
	String apellido;
	String telefono;
	String mail, direccion, localidad, codigoPostal;
	int claveSeguridad;
	char claseCliente;
	String tipoTarjeta;
	double numeroTarjeta;
	double saldoEnCuenta;
	double deudaTarjeta;
	double costMantenimiento = 5000;
	//Constructores
	public  clienteL() {
		
	}
	
	public clienteL(int dNI, String nombre, String apellido, String telefono, String mail, String direccion,
			String localidad, String codigoPostal, int claveSeguridad, char claseCliente, String tipoTarjeta,
			double numeroTarjeta, double saldoEnCuenta, double deudaTarjeta) {
		DNI = dNI;
		this.nombre = nombre;
		this.apellido = apellido;
		this.telefono = telefono;
		this.mail = mail;
		this.direccion = direccion;
		this.localidad = localidad;
		this.codigoPostal = codigoPostal;
		this.claveSeguridad = claveSeguridad;
		this.claseCliente = claseCliente;
		this.tipoTarjeta = tipoTarjeta;
		this.numeroTarjeta = numeroTarjeta;
		this.saldoEnCuenta = saldoEnCuenta;
		this.deudaTarjeta = deudaTarjeta;
	}
	
	//Getters y Setters

	public int getDNI() {
		return DNI;
	}

	public void setDNI(int dNI) {
		DNI = dNI;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getLocalidad() {
		return localidad;
	}

	public void setLocalidad(String localidad) {
		this.localidad = localidad;
	}

	public String getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	public int getClaveSeguridad() {
		return claveSeguridad;
	}

	public void setClaveSeguridad(int claveSeguridad) {
		this.claveSeguridad = claveSeguridad;
	}

	public char getClaseCliente() {
		return claseCliente;
	}

	public void setClaseCliente(char claseCliente) {
		this.claseCliente = claseCliente;
	}

	public String getTipoTarjeta() {
		return tipoTarjeta;
	}

	public void setTipoTarjeta(String tipoTarjeta) {
		this.tipoTarjeta = tipoTarjeta;
	}

	public double getNumeroTarjeta() {
		return numeroTarjeta;
	}

	public void setNumeroTarjeta(double numeroTarjeta) {
		this.numeroTarjeta = numeroTarjeta;
	}

	public double getSaldoEnCuenta() {
		return saldoEnCuenta;
	}

	public void setSaldoEnCuenta(double saldoEnCuenta) {
		this.saldoEnCuenta = saldoEnCuenta;
	}

	public double getDeudaTarjeta() {
		return deudaTarjeta;
	}

	public void setDeudaTarjeta(double deudaTarjeta) {
		this.deudaTarjeta = deudaTarjeta;
	}
	
	public double cobranza() {
		deudaTarjeta = deudaTarjeta + costMantenimiento;
		
		
		System.out.println("Deuda total: " + deudaTarjeta);
		
		return deudaTarjeta;
	}
	
	public double liquidacion() {
		saldoEnCuenta = saldoEnCuenta - deudaTarjeta;
		System.err.println("Deuda cobrada" + saldoEnCuenta);
		return saldoEnCuenta;
	}
	
	public double intereses() {
		saldoEnCuenta = saldoEnCuenta * 1.10;
		return saldoEnCuenta;
	}

	
	public String fichaPersonal () {
		return "Datos del cliente [DNI=" + DNI + ", nombre=" + nombre + ", apellido=" + apellido + ", telefono=" + telefono
				+ ", mail=" + mail + ", direccion=" + direccion + ", localidad=" + localidad + ", codigoPostal="
				+ codigoPostal + ", claveSeguridad=" + claveSeguridad + ", claseCliente=" + claseCliente
				+ ", tipoTarjeta=" + tipoTarjeta + ", numeroTarjeta=" + numeroTarjeta + ", saldoEnCuenta="
				+ saldoEnCuenta + ", deudaTarjeta=" + deudaTarjeta + "]";
	}
	
	public void mostrarResumen() {
		System.out.println(fichaPersonal());
	}
	
}
