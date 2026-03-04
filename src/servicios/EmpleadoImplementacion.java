package servicios;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import controladores.Inicio;
import entidades.VentasDto;

/*
 * Clase que implementa las funciones del submenu empleado, que son añadir venta y calcular total diario
 */

public class EmpleadoImplementacion {
	
	/* * Método que permite añadir una venta a la lista de ventas, pidiendo al usuario el importe y asignando la fecha actual
 */
	public void aniadirVenta() {
		
		VentasDto venta = new VentasDto();
		venta.setId(idAutomatico());
		long importe;
		System.out.println("Indique el importe de la venta");
		importe = Inicio.sc.nextLong();
		venta.setImporte(importe);
		LocalDateTime fecha = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		String fechaActual = fecha.format(formatter);
	    venta.setFecha(fechaActual);
		Inicio.ListaVentas.add(venta);
		
	}
		/* * Método que genera un id automático para cada venta, sumando 1 al id de la última venta añadida a la lista*/
		private long idAutomatico() {
			long nuevoid;
			if(Inicio.ListaVentas.isEmpty()) {
				nuevoid = 1;
			}else {
				nuevoid = Inicio.ListaVentas.getLast().getId() + 1;
				
			}
			return nuevoid;
		}
		/* * Método que calcula el total de ventas de un día concreto,
		 *  pidiendo al usuario la fecha y sumando el importe de todas las ventas que coincidan con esa fecha*/	
	public void calculoTotalDiario() {
		
		String fecha;
		System.out.println("Introduzca la fecha (dd-MM-yyyy)");
		Inicio.sc.nextLine();
		fecha = Inicio.sc.next();
		long total = 0;
		
		for(VentasDto v : Inicio.ListaVentas) {
			if(v.getFecha().equals(fecha)) {	
				 total = total + v.getImporte();
				}
			
			}

		
		System.out.println("Total ventas:" + total+ " euros");
	
		}
	
	}


