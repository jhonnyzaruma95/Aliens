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
	public void testPrcioOjo() {
		
		Alien alien = new Alien(10, "Verde");
		
		assertEquals(0.5, alien.getPrecioOjo(), 0.001);
	}

}
