package academy;

public interface GameEngine {
    boolean applyGuess(char ch);
    String maskedWord();
    boolean isWon();
    boolean isLost();
    int missesLeft();
    String secret();
    GameCategory getCategory();
    GameDifficulty getDifficulty();
}
