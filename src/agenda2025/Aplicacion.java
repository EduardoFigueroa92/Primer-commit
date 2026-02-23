package agenda2025;

import java.util.Scanner;

public class Aplicacion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/**
		 * Documentación código
		 * @author eduardo.figueroa
		 * @version @
		 */
		Agenda miAgenda = new Agenda();
		int accion;
		do {
		System.out.println("**AGENDA 2025**");
		Scanner s = new Scanner(System.in);
		System.out.println("Selecciona una acción:");
		System.out.println("1) Añade un contacto");
		System.out.println("2) Modifica un contacto");
		System.out.println("3) Buscar y mostrar un contacto");
		System.out.println("4) Elimina un contacto");
		System.out.println("5) Muestra un contacto");
		System.out.println("7) Salir");
		accion = s.nextInt();
		s.nextLine();
		switch (accion) {
		case 0: 
			System.out.println("Saliendo de la app");
			break;
		case 1: 
			//Se piden los datos al usuario y se llama al método agregar contacto
			System.out.println("Nombre:");
			String nombre = s.nextLine();
			
			System.out.println("Apellido:");
			String apellido = s.nextLine();
			
			System.out.println("Teléfono móvil:");
			int telefonoMovil = s.nextInt();
			
			System.out.println("Teléfono fijo:");
			int telefonoFijo = s.nextInt();
			
			System.out.println("Teléfono trabajo:");
			int telefonoTrabajo = s.nextInt();
			
			s.nextLine();
			
			System.out.println("Correo electrónico:");
			String correoElectronico = s.nextLine();
			
			System.out.println("Dirección:");
			String direccion = s.nextLine();
			 
			Contacto c = new Contacto(nombre, apellido, telefonoMovil, telefonoFijo, telefonoTrabajo, correoElectronico, direccion);
			
			miAgenda.agregarContacto(c);

			break;
		case 2:
			//Llamada al método modificar contacto de la clase Agenda
			//Agenda.modificarContacto();
			break;
		case 3:
			/* Busca un contacto. Pide el nombre ó correo/tlf al usuario
			 * si es igual a uno que esté en guardado en la agenda lo muestra.
			 */
			System.out.println("Introduce el nombre del contacto que quieres buscar:");
			String nombreIntroducido= s.nextLine();
			miAgenda.buscarContacto(nombreIntroducido);
			
			break;
		case 4:
			//Agenda.eliminarContacto();
			System.out.println("Introduce el nombre del contacto que quieres eliminar");
			String nombreIntroducido2= s.nextLine();
			miAgenda.eliminarContacto(nombreIntroducido2);
			break;
		case 5:
			//Llamada al método buscar contacto de la clase Agenda
			//Agenda.buscarContacto();
			break;
		default:
				System.out.println("Opción no válida");
		}
		} while (accion != 0);
		

	}

	private static Object nextLine() {
		// TODO Auto-generated method stub
		return null;
	}

}
