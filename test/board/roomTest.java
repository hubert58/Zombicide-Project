package board;

import org.junit.jupiter.api.Test;
import Actor.Direction;
import Actor.Door;
import static org.junit.jupiter.api.Assertions.*;

public class roomTest {

    @Test
    public void testRoom() {
        Vector2 coord = new Vector2(0, 0); //  créer un objet Vector2
        Room room = new Room(coord); // Passer l'objet Vector2 au constructeur
        assertNotNull(room, "Room object should be created.");
    }

    @Test
    public void testGetD() {
        Vector2 coord = new Vector2(0, 0); // créer un objet Vector2
        Room room = new Room(coord); // Passer l'objet Vector2 au constructeur
        assertNotNull(room.getD(Direction.NORTH), "getD(Direction.NORTH) should return a Door object.");
        assertNotNull(room.getD(Direction.WEST), "getD(Direction.WEST) should return a Door object.");
        assertNotNull(room.getD(Direction.SOUTH), "getD(Direction.SOUTH) should return a Door object.");
        assertNotNull(room.getD(Direction.EAST), "getD(Direction.EAST) should return a Door object.");
    }
}
