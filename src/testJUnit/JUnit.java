import com.krakedev.maquinaAliens.Alien;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class JUnit {

    
    // PRUEBAS DEL CONSTRUCTOR
    

    @Test
    void testConstructorAsignacionCorrecta() {
        Alien alien = new Alien(15, "Verde");

        assertEquals(15, alien.getTamanio());
        assertEquals("Verde", alien.getColor());
        assertEquals(3.0, alien.getPrecioCuerpo());
        assertEquals(1.5, alien.getPrecioExtremidad());
        assertEquals(0.75, alien.getPrecioOjo());
        assertEquals(3.0, alien.getPrecioTotal());
    }

    @Test
    void testConstructorTamanoMinimo() {
        Alien alien = new Alien(2, "Azul");

        // Debe ajustarse automáticamente a 5
        assertEquals(5, alien.getTamanio());
    }

    @Test
    void testConstructorTamanoMaximo() {
        Alien alien = new Alien(50, "Rojo");

        // Debe ajustarse automáticamente a 30
        assertEquals(30, alien.getTamanio());
    }


    // PRUEBAS DE BRAZOS
   

    @Test
    void testAgregarBrazosValido() {
        Alien alien = new Alien(20, "Morado");

        boolean resultado = alien.agregarBrazos(4);

        assertTrue(resultado);
        assertEquals(4, alien.getNumeroBrazos());
    }

    @Test
    void testAgregarBrazosExcedeLimite() {
        Alien alien = new Alien(20, "Negro");

        boolean resultado = alien.agregarBrazos(11);

        assertFalse(resultado);
        assertEquals(0, alien.getNumeroBrazos());
    }

        
    // PRUEBAS DE PIERNAS
        

    @Test
    void testAgregarPiernasValido() {
        Alien alien = new Alien(20, "Gris");

        boolean resultado = alien.agregarPiernas(3);

        assertTrue(resultado);
        assertEquals(3, alien.getNumeroPies());
    }

    @Test
    void testAgregarPiernasCombinadoConBrazos() {
        Alien alien = new Alien(20, "Plateado");

        alien.agregarBrazos(6);
        boolean resultado = alien.agregarPiernas(4);

        assertTrue(resultado);
        assertEquals(6, alien.getNumeroBrazos());
        assertEquals(4, alien.getNumeroPies());
    }

    @Test
    void testAgregarPiernasExcedeLimiteTotal() {
        Alien alien = new Alien(20, "Dorado");

        alien.agregarBrazos(8);
        boolean resultado = alien.agregarPiernas(3);

        assertFalse(resultado);
        assertEquals(0, alien.getNumeroPies());
    }

        
    // PRUEBAS DE OJOS
        

    @Test
    void testAgregarOjosValidoTamanoPequeno() {
        Alien alien = new Alien(8, "Azul");

        boolean resultado = alien.agregarOjos(3);

        assertTrue(resultado);
        assertEquals(3, alien.getNumeroOjos());
    }

    @Test
    void testAgregarOjosExcedeLimiteTamanoPequeno() {
        Alien alien = new Alien(8, "Azul");

        boolean resultado = alien.agregarOjos(4);

        assertFalse(resultado);
        assertEquals(0, alien.getNumeroOjos());
    }

    @Test
    void testAgregarOjosValidoTamanoGrande() {
        Alien alien = new Alien(25, "Rojo");

        boolean resultado = alien.agregarOjos(7);

        assertTrue(resultado);
        assertEquals(7, alien.getNumeroOjos());
    }

    
    // PRUEBAS DE PRECIO TOTAL
    

    @Test
    void testCalculoPrecioTotal() {
        Alien alien = new Alien(20, "Verde");

        alien.agregarBrazos(2);
        alien.agregarPiernas(2);
        alien.agregarOjos(4);

        assertEquals(16.0, alien.getPrecioTotal());
    }
}