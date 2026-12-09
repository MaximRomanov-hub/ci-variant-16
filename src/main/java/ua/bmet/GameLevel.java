package ua.bmet;

public class GameLevel {

    private static final int XP_PER_LEVEL = 1000;

    // 0..999 xp -> 1 рівень, 1000..1999 xp -> 2 рівень і т.д.
    public static int levelFor(int xp) {
        if (xp < 0) {
            throw new IllegalArgumentException("Досвід (xp) не може бути від'ємним");
        }
        return (xp / XP_PER_LEVEL) + 1;
    }

    // Скільки xp залишилося до наступного рівня
    public static int xpToNextLevel(int xp) {
        if (xp < 0) {
            throw new IllegalArgumentException("Досвід (xp) не може бути від'ємним");
        }
        return XP_PER_LEVEL - (xp % XP_PER_LEVEL);
    }
}