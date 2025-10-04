package academy.cli;

public final class HangmanAscii {
    private HangmanAscii() {
    }

    private static final String[] STAGES = {
        """
          +---+
          |   |
              |
              |
              |
              |
        =========
        """,
        """
          +---+
          |   |
          O   |
              |
              |
              |
        =========
        """,
        """
          +---+
          |   |
          O   |
          |   |
              |
              |
        =========
        """,
        """
          +---+
          |   |
          O   |
         /|   |
              |
              |
        =========
        """,
        """
          +---+
          |   |
          O   |
         /|\\  |
              |
              |
        =========
        """,
        """
          +---+
          |   |
          O   |
         /|\\  |
         /    |
              |
        =========
        """,
        """
          +---+
          |   |
          O   |
         /|\\  |
         / \\  |
              |
        =========
        """
    };

    public static String stage(int misses, int maxMisses) {
        int totalStages = STAGES.length;
        int idx = (int) Math.round((double) misses / maxMisses * (totalStages - 1));
        if (idx < 0) idx = 0;
        if (idx >= totalStages) idx = totalStages - 1;
        return STAGES[idx];
    }
}
