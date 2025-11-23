package Miscellaneous;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class RarityTest {

    @Test
    public void testRarityValues() {
        assertEquals(4, Rarity.values().length);

        assertEquals(Rarity.COMMON, Rarity.values()[0]);
        assertEquals(Rarity.RARE, Rarity.values()[1]);
        assertEquals(Rarity.EPIC, Rarity.values()[2]);
        assertEquals(Rarity.LEGENDARY, Rarity.values()[3]);
    }
}
