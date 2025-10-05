package academy.engine;

import academy.models.GameCategory;
import academy.models.GameDifficulty;
import java.util.HashSet;
import java.util.Set;

public class InteractiveGameEngine implements GameEngine {
    private final String secret;
    private final String hint;
    private final GameDifficulty difficulty;
    private final GameCategory category;
    private final Set<Character> guessed = new HashSet<>();
    private int misses = 0;
    private final int maxMisses;

    public InteractiveGameEngine(String secret, String hint, GameDifficulty difficulty, GameCategory category, int maxMisses) {
        this.secret = secret;
        this.hint = hint;
        this.difficulty = difficulty;
        this.category = category;
        this.maxMisses = maxMisses;
    }

    @Override
    public GameCategory getCategory() {
        return category;
    }

    @Override
    public GameDifficulty getDifficulty() {
        return difficulty;
    }

    @Override
    public boolean applyGuess(char ch) {
        if (isWon() || isLost()) return false;
        char c = Character.toLowerCase(ch);
        boolean hit = containsIgnoreCase(secret, c);
        if (hit) {
            guessed.add(c);
        } else {
            if (!guessed.contains(c)) {
                misses++;
                guessed.add(c);
            }
        }
        return hit;
    }

    @Override
    public String maskedWord() {
        StringBuilder sb = new StringBuilder(secret.length());
        for (int i = 0; i < secret.length(); i++) {
            char s = secret.charAt(i);
            sb.append(guessed.contains(Character.toLowerCase(s)) ? s : '*');
        }
        return sb.toString();
    }

    @Override
    public boolean isWon() {
        for (int i = 0; i < secret.length(); i++) {
            if (!guessed.contains(Character.toLowerCase(secret.charAt(i)))) return false;
        }
        return true;
    }

    @Override
    public boolean isLost() {
        return misses >= maxMisses;
    }

    @Override
    public int missesLeft() {
        return Math.max(0, maxMisses - misses);
    }

    @Override
    public String secret() {
        return secret;
    }

    @Override
    public String hint() {
        return hint;
    }

    private static boolean containsIgnoreCase(String s, char ch) {
        char c = Character.toLowerCase(ch);
        for (int i = 0; i < s.length(); i++) {
            if (Character.toLowerCase(s.charAt(i)) == c) return true;
        }
        return false;
    }
}
