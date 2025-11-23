package Utilities;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class phialTest {
    
    @Test
    public void testPhial() {
        // Creation d'un objet Phial
        Phial phial = new Phial();

        // Test du constructeur
        assertEquals(1, phial.getNbPoint(), "Initial number of healed points should be 1");
        assertEquals("Phial", phial.toString(), "Initial toString() output should be 'Phial'");

        // Test de la méthode use()
        phial.use(); // Appel de la méthode use
        // Vérification que le nombre de points guéris est toujours 1 après l'appel de use()
        assertEquals(1, phial.getNbPoint(), "Number of healed points should remain 1 after calling use()");

        // Verification de l'état de l'objet après l'appel de la méthode use()
        assertEquals("Phial", phial.toString(), "toString() output should still be 'Phial' after calling use()");
    }
}
