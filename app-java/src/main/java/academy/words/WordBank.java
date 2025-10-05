package academy.words;

import academy.models.GameCategory;
import academy.models.GameDifficulty;

public interface WordBank {
    String randomWord(GameCategory category);

    GameCategory randomCategory();

    GameDifficulty randomDifficulty();

    String hintFor(String word);
}
