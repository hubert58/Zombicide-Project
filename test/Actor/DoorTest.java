package Actor; // Définition du package

// Importation des classes nécessaires pour les tests
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Définition de la classe de test
class DoorTest {
    // Annotation pour indiquer qu'il s'agit d'une méthode de test
    @Test
    // Définition de la méthode de test
    void testIsOpen() {
        // Création d'une instance de la classe Door
        Door door = new Door();
        
        // Vérification que l'attribut 'isOpen' de l'instance 'door' est bien égal à false
        // Ce qui signifie que la porte est fermée lors de sa création
        assertFalse(door.isOpen(), "Newly created door should be closed");

        // Appel de la méthode 'demolish' sur l'instance 'door'
        door.demolish();
        
        // Vérification que l'attribut 'isOpen' de l'instance 'door' est bien égal à true
        // Ce qui signifie que la porte est ouverte après l'appel de la méthode 'demolish'
        assertTrue(door.isOpen(), "Door should be open after demolish");
    }
} 
