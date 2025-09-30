package academy.models;

public enum GameDifficulty {
    EASY(8),
    NORMAL(6),
    HARD(4);

    private final int maxMisses;

    GameDifficulty(int maxMisses) {
        this.maxMisses = maxMisses;
    }

    public int maxMisses() {
        return maxMisses;
    }
}
