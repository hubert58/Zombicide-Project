package board;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class continentalTest {

    @Test
    public void testConstructor() {
        Vector2 coord = new Vector2(0, 0); //créer un objet Vector2
        continental continental = new continental(coord); // Passer l'objet Vector2 au constructeur
        assertNotNull(continental, "Continental object should be created.");
    }

    @Test
    public void testToString() {
        Vector2 coord = new Vector2(0, 0); // créer un objet Vector2
        continental continental = new continental(coord); // Passer l'objet Vector2 au constructeur
        assertEquals("C", continental.toString(), "toString should return 'C'.");
    }

}
