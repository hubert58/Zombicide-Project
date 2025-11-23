package Miscellaneous;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import Actor.Direction;
import board.Vector2;

public class ConverterTest {

    @Test
    public void testGetDirectionFromString() {
        Converter converter = new Converter();
        
        assertEquals(Direction.NORTH, converter.getDirectionFromString("NORTH"));
        assertEquals(Direction.SOUTH, converter.getDirectionFromString("SOUTH"));
        assertEquals(Direction.EAST, converter.getDirectionFromString("EAST"));
        assertEquals(Direction.WEST, converter.getDirectionFromString("WEST"));
        assertNull(converter.getDirectionFromString("INVALID_DIRECTION"));
    }

    @Test
    public void testGetCoordFromDirection() {
        Converter converter = new Converter();
        Vector2 coord = new Vector2(0, 0);

        assertEquals(new Vector2(-1, 0), converter.getCoordFromDirection(coord, Direction.NORTH));
        assertEquals(new Vector2(1, 0), converter.getCoordFromDirection(coord, Direction.SOUTH));
        assertEquals(new Vector2(0, -1), converter.getCoordFromDirection(coord, Direction.WEST));
        assertEquals(new Vector2(0, 1), converter.getCoordFromDirection(coord, Direction.EAST));
    }

    @Test
    public void testGetOppositeDirection() {
        Converter converter = new Converter();

        assertEquals(Direction.SOUTH, converter.getOppositeDirection(Direction.NORTH));
        assertEquals(Direction.NORTH, converter.getOppositeDirection(Direction.SOUTH));
        assertEquals(Direction.WEST, converter.getOppositeDirection(Direction.EAST));
        assertEquals(Direction.EAST, converter.getOppositeDirection(Direction.WEST));
    }
}


