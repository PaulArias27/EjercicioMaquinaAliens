package testJUnit;
import org.junit.jupiter.api.Test;

import com.krakedev.maquinaAliens.Alien;

public class JUnit {
    @Test
    public void testCrearAlienNormal(){
        Alien alien = new Alien(3, "red");
        assertEquals(alien.getTamanio(), 5);
    }
    
}
