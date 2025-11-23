package Weapons;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class chainsawTest {
    @Test
    public void testChainsawAttributes() {
        // Crée une nouvelle instance de la classe Chainsaw
        Chainsaw Chainsaw = new Chainsaw();
        
        // Vérifie si les attributs de l'objet Chainsaw sont correctement initialisés
        assertEquals(2, Chainsaw.getDiceCost()); // Coût en dés
        assertEquals(5, Chainsaw.getBrink()); // Seuil
        assertEquals(3, Chainsaw.getDamage()); // Dommages
        assertEquals(0, Chainsaw.getRangeMin()); // Portée minimale
        assertEquals(0, Chainsaw.getRangeMax()); // Portée maximale
        assertEquals("weapon name : chainsaw", Chainsaw.toString()); // Nom de l'arme
    }
}

