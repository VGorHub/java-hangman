package academy.words;

import academy.app.Application;
import academy.models.GameCategory;
import academy.models.GameDifficulty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import static java.util.Map.entry;

public class MapSetWordBank implements WordBank {
    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);

    private static final Map<GameCategory, List<String>> WORDS = Map.ofEntries(
        entry(GameCategory.GENERAL, List.of("окно", "волокно", "толокно", "дом", "дерево", "бабушка")),
        entry(GameCategory.ANIMALS, List.of("кот", "собака", "лисица", "енот", "волк")),
        entry(GameCategory.TECHNOLOGY, List.of("компьютер", "процессор", "алгоритм"))
    );

    private static final Map<String, String> HINTS = Map.ofEntries(
        entry("бабушка", "близкий родственник"),
        entry("окно", "есть в каждом доме"),
        entry("волк", "дикое животное"),
        entry("процессор", "мозг компьютера")
    );

    public MapSetWordBank() {
    }

    public String randomWord(GameCategory category) {
        var list = WORDS.getOrDefault(category, List.of());
        if (list.isEmpty()) {
            LOGGER.atInfo().log("Нет слов для категории: " + category);
            throw new IllegalStateException("Нет слов для категории: " + category);
        }
        int i = ThreadLocalRandom.current().nextInt(list.size());
        return list.get(i);
    }

    public GameCategory randomCategory() {
        var cats = WORDS.keySet().stream().toList();
        int i = ThreadLocalRandom.current().nextInt(cats.size());
        return cats.get(i);
    }

    public GameDifficulty randomDifficulty() {
        var diffs = GameDifficulty.values();
        int i = ThreadLocalRandom.current().nextInt(diffs.length);
        return diffs[i];
    }

    public String hintFor(String word) {
        if (word == null) return null;
        return HINTS.get(word.toLowerCase());
    }
}
