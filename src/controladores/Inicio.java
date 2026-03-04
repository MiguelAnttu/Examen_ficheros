package controladores;

/*
 * Clase que permite gestionar el programa que tendrá un menú principal con dos opciones: Gerencia y Empleado.
 */

import java.util.ArrayList;
import java.util.Scanner;

import entidades.VentasDto;
import servicios.MenuImplementacion;
import servicios.SubMenuEmpleado;
import servicios.SubMenuGerencia;

public class Inicio {
	public static ArrayList<VentasDto> ListaVentas = new ArrayList<>();
	public static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) {
	
		MenuImplementacion mi = new MenuImplementacion();
		SubMenuGerencia smg = new SubMenuGerencia();
		SubMenuEmpleado sme = new SubMenuEmpleado();
		boolean esCerradoMenu = false;
		byte opcion;
		do {
			mi.mostrarMenu();
			opcion = mi.OpcionUsuario();
			
		switch(opcion) {
		
		case 1:
			smg.accionarSubMenuGerencia();
			break;
			
		case 2:
			sme.accionarSubMenuEmpleados();
			break;
	    case 3:
	    	esCerradoMenu = true;
			break;
		default:
			System.out.println("Opcion no valida pruebe otra vez");
			break;
		
		
				}	
		}while(!esCerradoMenu);
		
	}

}
