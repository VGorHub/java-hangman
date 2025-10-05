package academy.engine;

import academy.models.GameCategory;
import academy.models.GameDifficulty;

public interface GameEngine {
    boolean applyGuess(char ch);

    String maskedWord();

    boolean isWon();

    boolean isLost();

    int missesLeft();

    String secret();

    String hint();

    GameCategory getCategory();

    GameDifficulty getDifficulty();
}
