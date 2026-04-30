package com.krakedev.aliens.tes;

import com.krakedev.aliens.Aliens;

public class TestContructor {
	public static void main(String[] args) {
		
		Aliens alien1=new Aliens(25,"Verde");
		alien1.calcularPrecioCuerpo();
		alien1.calcularPrecioExtremidades();
		alien1.calcularPrecioOjos();
		alien1.imprimir();
		
	}
	
}
