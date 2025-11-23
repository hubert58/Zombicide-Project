package board;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class vector2Test {

    @Test
    public void testVector2() {
        int x = 5;
        int y = 10;
        Vector2 vector = new Vector2(x, y);
        assertEquals(x, vector.getX(), "La valeur de x doit être égale à celle passée au constructeur");
        assertEquals(y, vector.getY(), "La valeur de y doit être égale à celle passée au constructeur");
    }

    @Test
    public void testSetX() {
        int x = 5;
        Vector2 vector = new Vector2(0, 0);
        vector.setX(x);
        assertEquals(x, vector.getX(), "La valeur de x doit être égale à celle passée à setX");
    }

    @Test
    public void testSetY() {
        int y = 10;
        Vector2 vector = new Vector2(0, 0);
        vector.setY(y);
        assertEquals(y, vector.getY(), "La valeur de y doit être égale à celle passée à setY");
    }
}
