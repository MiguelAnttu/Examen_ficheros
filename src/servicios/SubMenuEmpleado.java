package servicios;

import controladores.Inicio;

public class SubMenuEmpleado implements MenuInterfaz {

	@Override
	public void mostrarMenu() {
		System.out.println("-------MENU EMPLEADOS-------");
		System.out.println("1)Calculo total de ventas diario");
		System.out.println("2)Añadir venta");



	}

	@Override
	public byte OpcionUsuario() {
		byte opcion;
		System.out.println("Selecione una opción:");
		
		opcion = Inicio.sc.nextByte();
		
		
		return opcion;


	}
	public void accionarSubMenuEmpleados() {
		mostrarMenu();
		byte opcion = OpcionUsuario();
		EmpleadoImplementacion ei = new EmpleadoImplementacion();
		boolean esCerradoSubMenu = false;
		switch(opcion) {
		
		case 1:
			ei.calculoTotalDiario();
			esCerradoSubMenu = true;
			break;
		
		case 2:
			ei.aniadirVenta();
			esCerradoSubMenu = true;
			System.out.println("Añadiendo venta");
			break;
			
		default:
			System.out.println("Opcion no valida volviendo al menu principal");
			esCerradoSubMenu = true;
			break;
		
		}
	}

}
