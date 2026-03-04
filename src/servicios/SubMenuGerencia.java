package servicios;

import controladores.Inicio;
/*
 * Clase que implementa las funciones del submenu gerencia, que son mostrar ventas y hacer nuevo pedido
 */
public class SubMenuGerencia implements MenuInterfaz {

	@Override
	
	public void mostrarMenu() {
		System.out.println("-------MENU GERENCIA-------");
		System.out.println("1)Añadir a fichero hacer nuevo pedido");
		System.out.println("2)Hacer nuevo pedido");
		

	}

	@Override
	public byte OpcionUsuario() {
		byte opcion;
		
		System.out.println("Selecione una opción:");
		
		opcion = Inicio.sc.nextByte();
		
		return opcion;
	

	}
	
	public void accionarSubMenuGerencia() {
		mostrarMenu();
		byte opcion = OpcionUsuario();
		GerenciaImplementacion gi = new GerenciaImplementacion();
		boolean esCerradoSubMenu = false;
		switch(opcion) {
		
		case 1:
			gi.mostrarVentas();
			esCerradoSubMenu = true;
			break;
		case 2:
			esCerradoSubMenu = true;
			break;
			
		default:
			System.out.println("Opcion no valida volviendo al menu principa");
			esCerradoSubMenu = true;
			break;
		
		}
	}

}
