package servicios;

import controladores.Inicio;

public class MenuImplementacion implements MenuInterfaz {

	@Override
	public void mostrarMenu() {
		System.out.println("-------MENU PRINCIPAL-------");
		System.out.println("1)Menu Gerencia");
		System.out.println("2)Menu Empleados");
		System.out.println("3)Cerrar menu principal");
	}

	@Override
	public byte OpcionUsuario() {
		byte opcion;
		
		System.out.println("Selecione una opción:");
		
		opcion = Inicio.sc.nextByte();
		
		return opcion;
	

	}

}
