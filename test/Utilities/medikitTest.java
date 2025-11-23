package Utilities;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class medikitTest {
    
    @Test
    public void testMedikit() {
        // Création d'un objet Medikit
        Medikit medikit = new Medikit();

        // Test du constructeur
        assertEquals(1, medikit.getNbPoint(), "Initial number of healed points should be 1");
        assertEquals(4, medikit.getArea(), "Initial area should be 4");

        // Test de la méthode use()
        medikit.use(); // Appel de la méthode use
        // Ajout d'une assertion pour vérifier que le nombre de points guéris est toujours 1 après l'appel de use()
        assertEquals(1, medikit.getNbPoint(), "Number of healed points should remain 1 after calling use()");
    }
}
