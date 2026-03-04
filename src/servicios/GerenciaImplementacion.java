package servicios;

import controladores.Inicio;
import entidades.VentasDto;
/*
 * Clase que implementa las funciones del submenu gerencia, que son mostrar ventas y hacer nuevo pedido
 */
public class GerenciaImplementacion {
	/* * Método que muestra todas las ventas de un día concreto,
	 *  pidiendo al usuario la fecha y mostrando todas las ventas que coincidan con esa fecha*/	
	public void mostrarVentas() {
		String fecha;
		System.out.println("Introduzca la fecha (dd-MM-yyyy)");
		Inicio.sc.nextLine();
		fecha = Inicio.sc.next();
		for(VentasDto v : Inicio.ListaVentas) {
			if(v.getFecha().equals(fecha)) {
			System.out.println(v.toString());
			}
		}		
	}
}
