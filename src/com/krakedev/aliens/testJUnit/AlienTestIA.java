package com.krakedev.aliens.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class AlienTestIA {
	
	// PRUEBA 1: Verificar que los atributos se asignen correctamente
    // cuando se crea un Alien con valores normales.
    @Test
    public void testValoresNormales() {

        Alien alien = new Alien(15, "Verde");

        assertEquals(15, alien.getTamanio());
        assertEquals("Verde", alien.getColor());

        // Los atributos no inicializados tienen valor 0.
        assertEquals(0, alien.getNumeroOjos());
        assertEquals(0, alien.getNumeroBrazos());
        assertEquals(0, alien.getNumeroPies());
    }

    // PRUEBA 2: Verificar que el tamaño mínimo permitido sea 5.
    @Test
    public void testTamanioMinimo() {

        Alien alien = new Alien(5, "Azul");

        assertEquals(5, alien.getTamanio());
        assertEquals("Azul", alien.getColor());
    }

    // PRUEBA 3: Verificar que el tamaño máximo permitido sea 30.
    @Test
    public void testTamanioMaximo() {

        Alien alien = new Alien(30, "Rojo");

        assertEquals(30, alien.getTamanio());
        assertEquals("Rojo", alien.getColor());
    }

    // PRUEBA 4: Verificar que un tamaño menor a 5
    // se ajuste automáticamente al mínimo permitido.
    @Test
    public void testTamanioMenorAlMinimo() {

        Alien alien = new Alien(2, "Amarillo");

        assertEquals(5, alien.getTamanio());
    }

    // PRUEBA 5: Verificar que un tamaño mayor a 30
    // se ajuste automáticamente al máximo permitido.
    @Test
    public void testTamanioMayorAlMaximo() {

        Alien alien = new Alien(40, "Morado");

        assertEquals(30, alien.getTamanio());
    }

    // PRUEBA 6: Verificar el cálculo de los precios
    // utilizando un tamaño normal de 20.
    @Test
    public void testCalculoPrecios() {

        Alien alien = new Alien(20, "Verde");

        assertEquals(2.0, alien.getPrecioExtremidad(), 0.001);
        assertEquals(1.0, alien.getPrecioOjo(), 0.001);
        assertEquals(4.0, alien.getPrecioCuerpo(), 0.001);
    }

    // PRUEBA 7: Verificar que los precios se calculen
    // correctamente cuando el tamaño ingresado es menor a 5.
    @Test
    public void testPreciosConTamanioMenorAlMinimo() {

        Alien alien = new Alien(2, "Azul");

        assertEquals(5, alien.getTamanio());
        assertEquals(0.5, alien.getPrecioExtremidad(), 0.001);
        assertEquals(0.25, alien.getPrecioOjo(), 0.001);
        assertEquals(1.0, alien.getPrecioCuerpo(), 0.001);
    }

    // PRUEBA 8: Verificar que los precios se calculen
    // correctamente cuando el tamaño ingresado supera 30.
    @Test
    public void testPreciosConTamanioMayorAlMaximo() {

        Alien alien = new Alien(40, "Rojo");

        assertEquals(30, alien.getTamanio());
        assertEquals(3.0, alien.getPrecioExtremidad(), 0.001);
        assertEquals(1.5, alien.getPrecioOjo(), 0.001);
        assertEquals(6.0, alien.getPrecioCuerpo(), 0.001);
    }

    // PRUEBA 9: Verificar los precios cuando el tamaño
    // se encuentra exactamente en el límite mínimo.
    @Test
    public void testPreciosLimiteMinimo() {

        Alien alien = new Alien(5, "Blanco");

        assertEquals(0.5, alien.getPrecioExtremidad(), 0.001);
        assertEquals(0.25, alien.getPrecioOjo(), 0.001);
        assertEquals(1.0, alien.getPrecioCuerpo(), 0.001);
    }

    // PRUEBA 10: Verificar los precios cuando el tamaño
    // se encuentra exactamente en el límite máximo.
    @Test
    public void testPreciosLimiteMaximo() {

        Alien alien = new Alien(30, "Negro");

        assertEquals(3.0, alien.getPrecioExtremidad(), 0.001);
        assertEquals(1.5, alien.getPrecioOjo(), 0.001);
        assertEquals(6.0, alien.getPrecioCuerpo(), 0.001);
    }

}
