package Weapons;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class pistolTest {
    @Test
    public void testpistolAttributes() {
        // Crée une nouvelle instance de la classe Pistol
        Pistol pistol = new Pistol();
        
        // Vérifie si les attributs de l'objet Pistol sont correctement initialisés
        assertEquals(1, pistol.getDiceCost()); // Coût en dés
        assertEquals(4, pistol.getBrink()); // Seuil
        assertEquals(1, pistol.getDamage()); // Dommages
        assertEquals(0, pistol.getRangeMin()); // Portée minimale
        assertEquals(1, pistol.getRangeMax()); // Portée maximale
        assertEquals("weapon name : pistol", pistol.toString()); // Nom de l'arme
    }
}
