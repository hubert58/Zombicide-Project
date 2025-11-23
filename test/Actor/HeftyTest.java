package Actor; // Définition du package

// Importation des classes nécessaires pour les tests
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import board.Vector2;

// Définition de la classe de test
public class HeftyTest {

    // Annotation pour indiquer qu'il s'agit d'une méthode de test
    @Test
    public void testZombieInitialization() {
        // Création d'une instance de la classe Hefty
        // Ici, 'zombie' est une instance de la classe Hefty
        Hefty zombie = new Hefty(new Vector2(0, 0)); // Ajout des coordonnées pour le constructeur
        // Vérification que l'attribut 'hp' de l'instance 'zombie' est bien égal à 6
        assertEquals(2, zombie.getHp());

        // Vérification que l'attribut 'damage' de l'instance 'zombie' est bien égal à 3
        assertEquals(4, zombie.getDamage());

        // Vérification que l'attribut 'role' de l'instance 'zombie' est bien égal à "Hefty"
        assertEquals("Hefty", zombie.getRole());
    }
}
