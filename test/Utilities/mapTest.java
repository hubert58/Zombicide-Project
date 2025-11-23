package Utilities;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import Miscellaneous.*;

public class mapTest {

    @Test
    public void testMapConstructor() {
        // Création d'une instance de la classe Map
        Map map = new Map();

        // Vérification des valeurs initialisées dans le constructeur
        assertEquals("map", map.getUtilityName(), "Utility name should be 'map'");
        assertEquals(Rarity.RARE, map.getRarity(), "Rarity should be 'RARE'");
    }

    @Test
    public void testMapUse() {
        // Création d'une instance de la classe Map
        Map map = new Map();

        // Test de la méthode use() (à implémenter selon le comportement souhaité)
        map.use();
        // Ici, vous pouvez ajouter des assertions supplémentaires pour tester le comportement de use()
        // Par exemple, vérifier si l'utilisation de la carte modifie correctement l'état du jeu ou des objets associés.
    }
}
