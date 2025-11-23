package Weapons;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class crowbarTest {
    @Test
    public void testCrowbarAttributes() {
        // Crée une nouvelle instance de la classe Crowbar
        Crowbar Crowbar = new Crowbar();
        
        // Vérifie si les attributs de l'objet Crowbar sont correctement initialisés
        assertEquals(1, Crowbar.getDiceCost()); // Coût en dés
        assertEquals(4, Crowbar.getBrink()); // Seuil
        assertEquals(1, Crowbar.getDamage()); // Dommages
        assertEquals(0, Crowbar.getRangeMin()); // Portée minimale
        assertEquals(0, Crowbar.getRangeMax()); // Portée maximale
        assertEquals("weapon name : crowbar", Crowbar.toString()); // Nom de l'arme
    }
}
