package board;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class streetTest {

    @Test
    public void testConstructor() {
        Vector2 coord = new Vector2(0, 0); // Vous devez créer un objet Vector2
        Street street = new Street(true, coord); // Passez l'objet Vector2 et un booléen au constructeur
        assertNotNull(street, "Street object should be created.");
        assertTrue(street.isManHoleCover(), "Manhole cover should be present.");
    }

    @Test
    public void testShowLayer() {
        Vector2 coord = new Vector2(0, 0); // Vous devez créer un objet Vector2
        Street street = new Street(true, coord); // Passez l'objet Vector2 et un booléen au constructeur
        char[] layer = street.showLayer(1);
        assertEquals('O', layer[1], "showLayer should return 'O' for manhole cover present.");

        street = new Street(false, coord); // Passez l'objet Vector2 et un booléen au constructeur
        layer = street.showLayer(1);
        assertEquals('S', layer[1], "showLayer should return 'S' for manhole cover not present.");
    }
}
