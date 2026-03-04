package entidades;

import java.time.LocalDateTime;
/*
 * Clase que representa una venta, con un id, un importe y una fecha
 */
public class VentasDto {

private long id;
private long importe;
private String fecha;

public long getId() {
	return id;
}
public void setId(long id) {
	this.id = id;
}
public long getImporte() {
	return importe;
}
public void setImporte(long importe) {
	this.importe = importe;
}
public String getFecha() {
	return fecha;
}
public void setFecha(String fecha) {
	this.fecha = fecha;
}
@Override

/* * Método que devuelve una cadena con la información de la venta, para mostrarla por pantalla*/

public String toString() {
	return
			"..........\n Venta número:" + id + "\n" +
			"Euros:" + importe + "\n" +
			"Fecha:" + fecha + "\n..........";
}

	
	
}
