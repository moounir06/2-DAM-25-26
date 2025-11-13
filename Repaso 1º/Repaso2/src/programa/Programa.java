package programa;

import clases.GestorTrabajos;

public class Programa {

	public static void main(String[] args) {
		//1
		GestorTrabajos gestor = new GestorTrabajos();
		//2
		gestor.altaResponsable("54321", "responsable1");
		gestor.altaResponsable("12345", "responsable2");
		gestor.altaResponsable("12345", "responsable3");
		//3
		gestor.listarResponsables();
		//4
		System.out.println(gestor.buscarResponsable("12345"));
		System.out.println(gestor.buscarResponsable("123456"));
		//5
		gestor.altaTrabajo("trabajo1", "cliente1", 10.0, "2019-04-02");
		gestor.altaTrabajo("trabajo2", "cliente2", 10.0, "2019-05-02");
		gestor.altaTrabajo("trabajo3", "cliente3", 10.0, "2018-04-02");
		//6
		gestor.asignarResponsable("12345", "trabajo1");
		gestor.asignarResponsable("12345", "trabajo2");
		//7
		gestor.listarTrabajosDeResponsable("12345");
		//8
		System.out.println();
		gestor.listarTrabajosAnno(2019);
		//9
		gestor.eliminarTrabajo("trabajo2");
		//10
		gestor.listarTrabajosDeResponsable("12345");
		//11
		gestor.ere();
		gestor.listarResponsables();
		
	}

}

