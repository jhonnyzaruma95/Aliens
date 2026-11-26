package com.krakedev.aliens.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class TestAlienJUnit {
	
	@Test
	public void testAtributos() {
		
		Alien alien = new Alien(10, "Verde");
		
		assertEquals(10, alien.getTamanio());
		assertEquals("Verde", alien.getColor());
		
		assertEquals(0, alien.getNumeroOjos());
		assertEquals(0, alien.getNumeroBrazos());
		assertEquals(0, alien.getNumeroPies());
	}
	
	@Test
	public void testTamanioMinimo() {
		
		Alien alien = new Alien(2, "Rojo");
		
		assertEquals(5, alien.getTamanio());
	}
	
	@Test
	public void testTamanioMaximo() {
		
		Alien alien = new Alien(40, "Azul");
		
		assertEquals(30, alien.getTamanio());
	}
	
	@Test
	public void testTamanioCorrecto() {
		
		Alien alien = new Alien(20, "Amarillo");
		
		assertEquals(20, alien.getTamanio());
	}
	
	
	@Test
	public void testPrecioCuerpo() {
		
		Alien alien = new Alien(10, "Verde");
		
		assertEquals(2.0, alien.getPrecioCuerpo(), 0.001);
	}
	
	@Test
	public void testPrecioExtremidad() {
		
		Alien alien = new Alien(10, "Verde");
		
		assertEquals(1.0, alien.getPrecioExtremidad(), 0.001);
	}
	
	@Test
	public void testPrecioOjo() {
		
		Alien alien = new Alien(10, "Verde");
		
		assertEquals(0.5, alien.getPrecioOjo(), 0.001);
	}
	
	@Test
	public void testAgregarBrazosValido() {
		
		Alien alien = new Alien(15, "Verde");
		
		assertEquals(true, alien.agregarBrazos(5));
		
		assertEquals(5, alien.getNumeroBrazos());
	}
	
	
	@Test
	public void testAgregarPiernasValido() {
		
		Alien alien = new Alien(15, "Azul");
		
		assertEquals(true, alien.agregarPiernas(4));
		
		assertEquals(4, alien.getNumeroPies());
	}
	
	@Test
	public void testAgregarBrazosLimite() {
		
		Alien alien = new Alien(15, "Rojo");
		
		assertEquals(true, alien.agregarBrazos(10));
		
		assertEquals(10, alien.getNumeroBrazos());
	}
	
	@Test
    public void testAgregarBrazosExcedeLimite() {

        Alien alien = new Alien(15, "Verde");

        assertEquals(false, alien.agregarBrazos(11));

        assertEquals(0, alien.getNumeroBrazos());
    }
	
	 @Test
	    public void testAgregarPiernasExcedeLimite() {

	        Alien alien = new Alien(15, "Amarillo");

	        assertEquals(false, alien.agregarPiernas(12));

	        assertEquals(0, alien.getNumeroPies());
	    }
	 
	 // Agregar primero brazos y después piernas.
	    @Test
	    public void testAgregarBrazosYLuegoPiernas() {

	        Alien alien = new Alien(15, "Morado");

	       
	        assertEquals(true, alien.agregarBrazos(4));

	        
	        assertEquals(true, alien.agregarPiernas(6));

	        assertEquals(4, alien.getNumeroBrazos());
	        assertEquals(6, alien.getNumeroPies());
	    }

	   
	    // Intentar superar el límite acumulando brazos y piernas.
	    @Test
	    public void testExtremidadesExcedenLimite() {

	        Alien alien = new Alien(15, "Blanco");

	       
	        assertEquals(true, alien.agregarBrazos(6));

	      
	        assertEquals(false, alien.agregarPiernas(5));

	     
	        assertEquals(6, alien.getNumeroBrazos());
	        assertEquals(0, alien.getNumeroPies());
	    }

	    // PRUEBA 8: Caso combinado.
	    // Agregar primero piernas y después brazos.
	    @Test
	    public void testAgregarPiernasYLuegoBrazos() {

	        Alien alien = new Alien(15, "Naranja");

	        assertEquals(true, alien.agregarPiernas(3));

	        assertEquals(true, alien.agregarBrazos(7));

	        assertEquals(3, alien.getNumeroPies());
	        assertEquals(7, alien.getNumeroBrazos());
	    }
	 

}
