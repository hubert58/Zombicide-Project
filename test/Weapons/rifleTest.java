package Weapons;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class rifleTest {
    @Test
    public void testRifleAttributes() {
        // Crée une nouvelle instance de la classe Rifle
        Rifle rifle = new Rifle();
        
        // Vérifie si les attributs de l'objet Rifle sont correctement initialisés
        assertEquals(2, rifle.getDiceCost()); // Coût en dés
        assertEquals(4, rifle.getBrink()); // Seuil
        assertEquals(1, rifle.getDamage()); // Dommages
        assertEquals(1, rifle.getRangeMin()); // Portée minimale
        assertEquals(3, rifle.getRangeMax()); // Portée maximale
        assertEquals("weapon name : rifle", rifle.toString()); // Nom de l'arme
    }
}
