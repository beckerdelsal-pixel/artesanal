package com.krakedev.artesanal.test;

import com.krakedev.artesanal.Maquina;

public class TestAtributos {

	public static void main(String[] args) {
		Maquina rubia = new Maquina("Pilsener","Cerveza Rubia",0.02,10000,"A001");
		
		rubia.imprimir();
		
		rubia.setNombreCerveza("Golden Ale");
		rubia.setDescripcion("Cerveza con un aroma mas intenso...");
		
		rubia.imprimir();
	}

}
