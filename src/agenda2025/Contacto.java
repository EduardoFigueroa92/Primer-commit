package agenda2025;

public class Contacto {
	
	
	 //Declaro los atributos
	String nombre;
	String apellido;
	int telefonoMovil;
	int telefonoFijo;
	int telefonoTrabajo;
	String correoElectronico;
	String direccionPostal;
	
	
	//Constructor
	public Contacto(String nombre, String apellido, int telefonoMovil, int telefonoFijo, int telefonoTrabajo, String correoElectronico, String direccionPostal) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.telefonoMovil = telefonoMovil;
		this.telefonoFijo = telefonoFijo;
		this.telefonoTrabajo = telefonoTrabajo;
		this.correoElectronico = correoElectronico;
		this.direccionPostal = direccionPostal;
	}
	
	
	/**
	 * Métodos GET y SET para mostrar y modificar los datos.
	 *  */
	//Métodos GET y SET de nombre
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre= nombre;
	}
	
	
	//Métodos GET y SET de apellido
	public String getApellido() {
		return apellido;
	}
	
	public void setApellido(String apellido) {
		this.apellido= apellido;
	}
	
	
	//Métodos GET y SET de telefonoMovil
	public int getTelefonoMovil() {
		return telefonoMovil;
	}
	
	public void setTelefonoMovil(int telefonoMovil) {
		this.telefonoMovil= telefonoMovil;
	}
	
	
	//Métodos GET y SET de telefonoFijo
	public int getTelefonoFijo() {
		return telefonoFijo;
	}
	
	public void setTelefonoFijo(int telefonoFijo) {
		this.telefonoFijo = telefonoFijo;
	}
	
	
	//Métodos GET y SET de telefonoTrabajo
	public int getTelefonoTrabajo() {
		return telefonoTrabajo;
	}
	
	public void setTelefonoTrabajo(int telefonoTrabajo) {
		this.telefonoTrabajo = telefonoTrabajo;
	}
	
	
	//Métodos GET y SET de correoElectronico
	public String getCorreoElectronico() {
		return correoElectronico;
	}
	
	public void setCorreoElectronico(String correoElectronico) {
		this.correoElectronico = correoElectronico;
	}
	
	
	//Métodos GET y SET de direccionPostal
	public String getDireccionPostal() {
		return direccionPostal;
	}
	
	public void setDireccionPostal(String direccionPostal) {
		this.direccionPostal = direccionPostal;
	}
	

}
