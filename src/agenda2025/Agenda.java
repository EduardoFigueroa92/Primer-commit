package agenda2025;

import java.util.ArrayList;
import java.util.Scanner;

public class Agenda {

	/**
	 * Clase agenda
	 * 
	 * @author Eduardo Figueroa
	 * @version 1.0
	 * @param
	 */

	// SE declara la lista de contactos
	private ArrayList<Contacto> listaContactos;

	public Agenda() {
		// Dentro del constructor se crea la lista de contactos
		listaContactos = new ArrayList<>();
	}

	// MÉTODOS
	public void agregarContacto(Contacto c) {
		listaContactos.add(c);
		System.out.println("Contacto agregado.");
	}

	public void modificarContacto() {

	}

	public boolean eliminarContacto(String nombreIntroducido2) {
		/*
		 * Tiene que solicitar un nombre y si ese nombre existe en la agenda eliminarlo,
		 * es decir, se pasa a true isRemove.
		 * PARA RECORRER LAS ARRAY LIST SE USA EL .SIZE() , NO EL .LENGTH()
		 * A un elemento de una Array List se accede así: .get(i)
		 */
		boolean isRemove = false;
		
		//for(Contacto c : listaContactos) {
			//if(c.getNombre().equals(nombreIntroducido2)) {
			for(int i=0 ; i < listaContactos.size() ; i++) {
				if(listaContactos.get(i).getNombre().equals(nombreIntroducido2)) {
					System.out.println("Contacto eliminado");
					isRemove = true;
				}
			}	
		
	}

	
	public void buscarContacto(String nombreIntroducido) {
		/* Debo introducir un nombre, hace una comparación para
		 * encontrarlo, es decir, si el nombre que introduces es
		 * igual a uno existente, lo imrpime por pantalla.
		*/
		for(Contacto c : listaContactos) {
			if(c.getNombre().equals(nombreIntroducido)) {
				System.out.println("Nombre: " + c.getNombre());
				System.out.println("Apellido: " + c.getApellido());
				System.out.println("Telefono móvil: " + c.getTelefonoMovil());
				System.out.println("Telefono fijo: " + c.getTelefonoFijo());
				System.out.println("Teléfono trabajo: " + c.getTelefonoTrabajo());
				System.out.println("Correo electrónico: " + c.getCorreoElectronico());
				System.out.println("Dirección: " + c.getDireccionPostal());
				System.out.println();
				return;
		}
			
		}
			System.out.println("Ese contacto no está registrado");
		}
	}