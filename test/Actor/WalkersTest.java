package Actor;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import board.Vector2;

public class WalkersTest {

    @Test
    public void testZombieInitialization() {
        Vector2 coord = new Vector2(0, 0); // Créez un nouveau Vector2
        Walkers zombie = new Walkers(coord); // Passez le Vector2 à la nouvelle instance de Walkers

        assertEquals(1, zombie.getHp());
        assertEquals(1, zombie.getDamage());
        assertEquals("Walker", zombie.getRole());
    }
}
