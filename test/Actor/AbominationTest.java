package Actor;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import board.Vector2;

public class abominationTest {

    @Test
    public void testAbominationCreation() {
        Vector2 coord = new Vector2(0, 0);
        Abomination abomination = new Abomination(coord);

        assertEquals(3, abomination.getHealth());
        assertEquals(6, abomination.getAttack());
        assertEquals("Abomination", abomination.getName());
        assertEquals(coord, abomination.getCoord());
    }
} 
