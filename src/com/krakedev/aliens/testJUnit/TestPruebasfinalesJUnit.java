package com.krakedev.aliens.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.krakedev.aliens.Alien;

public class TestPruebasfinalesJUnit {
	
    // PRUEBA 1: Verificar el cálculo correcto del precio total.
    @Test
    public void testCalculoCorrectoPrecioTotal() {

        Alien alien = new Alien(20, "Verde");

        alien.agregarBrazos(2);
        alien.agregarPiernas(3);
        alien.agregarOjos(2);

        // Cuerpo: 20 * 0.20 = 4
        // Extremidades: 5 * 2 = 10
        // Ojos: 2 * 1 = 2
        // Total esperado: 16
        assertEquals(16.0, alien.getPrecioTotal(), 0.001);
    }


    // PRUEBA 2: Verificar que se puedan agregar brazos correctamente.
    @Test
    public void testAgregarBrazosCorrectamente() {

        Alien alien = new Alien(15, "Azul");

        assertEquals(true, alien.agregarBrazos(4));

        assertEquals(4, alien.getNumeroBrazos());
    }


    // PRUEBA 3: Verificar que se puedan agregar piernas correctamente.
    @Test
    public void testAgregarPiernasCorrectamente() {

        Alien alien = new Alien(15, "Rojo");

        assertEquals(true, alien.agregarPiernas(3));

        assertEquals(3, alien.getNumeroPies());
    }


    // PRUEBA 4: Verificar que se puedan agregar ojos correctamente.
    @Test
    public void testAgregarOjosCorrectamente() {

        Alien alien = new Alien(15, "Morado");

        assertEquals(true, alien.agregarOjos(5));

        assertEquals(5, alien.getNumeroOjos());
    }


    // PRUEBA 5: Verificar que no se puedan agregar
    // más de 10 extremidades entre brazos y piernas.
    @Test
    public void testLimiteExtremidades() {

        Alien alien = new Alien(20, "Verde");

        assertEquals(true, alien.agregarBrazos(6));

        assertEquals(true, alien.agregarPiernas(4));

        // Ya tiene 10 extremidades.
        assertEquals(false, alien.agregarBrazos(1));

        assertEquals(6, alien.getNumeroBrazos());
        assertEquals(4, alien.getNumeroPies());
    }


    // PRUEBA 6: Verificar que no se agreguen ojos
    // cuando se supera el máximo permitido.
    @Test
    public void testLimiteOjos() {

        Alien alien = new Alien(15, "Azul");

        assertEquals(true, alien.agregarOjos(5));

        // El máximo para tamaño 15 es 5.
        assertEquals(false, alien.agregarOjos(1));

        assertEquals(5, alien.getNumeroOjos());
    }


    // PRUEBA 7: Verificar que el precio total
    // se actualice al agregar diferentes elementos.
    @Test
    public void testActualizacionPrecioTotal() {

        Alien alien = new Alien(20, "Amarillo");

        // Agregamos 2 brazos.
        assertEquals(true, alien.agregarBrazos(2));
        assertEquals(8.0, alien.getPrecioTotal(), 0.001);

        // Agregamos 2 piernas.
        assertEquals(true, alien.agregarPiernas(2));
        assertEquals(12.0, alien.getPrecioTotal(), 0.001);

        // Agregamos 3 ojos.
        assertEquals(true, alien.agregarOjos(3));
        assertEquals(15.0, alien.getPrecioTotal(), 0.001);
    }


    // PRUEBA 8: Verificar que el precio no cambie
    // cuando se intenta agregar una cantidad inválida.
    @Test
    public void testPrecioNoCambiaAlExcederLimite() {

        Alien alien = new Alien(20, "Negro");

        assertEquals(true, alien.agregarBrazos(10));

        double precioAnterior = alien.getPrecioTotal();

        assertEquals(false, alien.agregarPiernas(2));

        assertEquals(precioAnterior, alien.getPrecioTotal(), 0.001);

        assertEquals(10, alien.getNumeroBrazos());
        assertEquals(0, alien.getNumeroPies());
    }


    // PRUEBA 9: Verificar que no se acepten cantidades negativas.
    @Test
    public void testCantidadNegativa() {

        Alien alien = new Alien(15, "Blanco");

        assertEquals(false, alien.agregarBrazos(-2));
        assertEquals(false, alien.agregarPiernas(-3));
        assertEquals(false, alien.agregarOjos(-1));

        assertEquals(0, alien.getNumeroBrazos());
        assertEquals(0, alien.getNumeroPies());
        assertEquals(0, alien.getNumeroOjos());
    }


    // PRUEBA 10: Verificar que se puedan agregar
    // exactamente 7 ojos para un alien de 25 cm.
    @Test
    public void testMaximoOjosTamanioGrande() {

        Alien alien = new Alien(25, "Naranja");

        assertEquals(true, alien.agregarOjos(7));

        assertEquals(7, alien.getNumeroOjos());

        // Precio cuerpo: 5
        // Precio ojos: 7 * 1.25 = 8.75
        assertEquals(13.75, alien.getPrecioTotal(), 0.001);
    }

 
	
	
}
