package ua.bmet;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class GameLevelTest {

    @Test
    void zeroXpGivesFirstLevel() {
        assertEquals(1, GameLevel.levelFor(0));
        assertEquals(1000, GameLevel.xpToNextLevel(0));
    }

    @Test
    void boundaryValuesBetweenLevels() {
        assertEquals(1, GameLevel.levelFor(999));
        assertEquals(2, GameLevel.levelFor(1000));
        assertEquals(3, GameLevel.levelFor(2500));
    }

    @Test
    void xpToNextLevelCalculatedCorrectly() {
        assertEquals(1, GameLevel.xpToNextLevel(999));
        assertEquals(1000, GameLevel.xpToNextLevel(1000));
        assertEquals(500, GameLevel.xpToNextLevel(2500));
    }

    @Test
    void negativeXpInLevelForThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> GameLevel.levelFor(-1));
    }

    @Test
    void negativeXpInXpToNextLevelThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> GameLevel.xpToNextLevel(-50));
    }
}
