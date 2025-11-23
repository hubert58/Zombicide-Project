package board;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class drugStoreTest {

    @Test
    public void testConstructor() {
        Vector2 coord = new Vector2(0, 0); // Vous devez créer un objet Vector2
        DrugStore drugStore = new DrugStore(coord); // Passez l'objet Vector2 au constructeur
        assertNotNull(drugStore, "DrugStore object should be created.");
    }

    @Test
    public void testToString() {
        Vector2 coord = new Vector2(0, 0); // Vous devez créer un objet Vector2
        DrugStore drugStore = new DrugStore(coord); // Passez l'objet Vector2 au constructeur
        assertEquals("D", drugStore.toString(), "toString should return 'D'.");
    }

}
