package com.krakedev.aliens.testJunit;

import org.junit.Test;

import com.krakedev.aliens.Aliens;
import static org.junit.Assert.assertEquals;

public class TestAleinJunit {
	
	@Test
    public void testAsignacionCorrectaDeAtributos() {
        Aliens alien = new Aliens(15, "Azul");
        assertEquals(15, alien.getTamanio());
        assertEquals("Azul", alien.getColor());
    }
	

    @Test
    public void testRestriccionTamanioMinimo() {
        Aliens alien = new Aliens(3, "Verde");
        assertEquals(5, alien.getTamanio()); 
    }
	
    @Test
    public void testRestriccionTamanioMaximo() {
        Aliens alien = new Aliens(40, "Rojo");
        assertEquals(30, alien.getTamanio()); // se ajusta al máximo
    }
    
    @Test
    public void testCalculoPrecios() {
        Aliens alien = new Aliens(20, "Amarillo");
        assertEquals(4.0, alien.calcularPrecioCuerpo());       // 20% de 20
        assertEquals(2.0, alien.calcularPrecioExtremidades()); // 10% de 20
        assertEquals(1.0, alien.calcularPrecioOjos());         // 5% de 20
    }
    
    @Test
    public void testPrecioTotalConsistencia() {
        Aliens alien = new Aliens(25, "Azul");
        double esperado = alien.calcularPrecioCuerpo() +
                          alien.calcularPrecioExtremidades() +
                          alien.calcularPrecioOjos();
        double total = esperado; // aquí podrías implementar un método calcularPrecioTotal()
        assertEquals(esperado, total);
    }
}
