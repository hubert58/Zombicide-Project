package Weapons;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class axeTest {
    @Test
    public void testAxeAttributes() {
        // Crée une nouvelle instance de la classe Axe
        Axe Axe = new Axe();
        
        // Vérifie si les attributs de l'objet Axe sont correctement initialisés
        assertEquals(1, Axe.getDiceCost()); // Coût en dés
        assertEquals(4, Axe.getBrink()); // Seuil
        assertEquals(2, Axe.getDamage()); // Dommages
        assertEquals(0, Axe.getRangeMin()); // Portée minimale
        assertEquals(0, Axe.getRangeMax()); // Portée maximale
        assertEquals("weapon name : Axe", Axe.toString()); // Nom de l'arme
    }
}
