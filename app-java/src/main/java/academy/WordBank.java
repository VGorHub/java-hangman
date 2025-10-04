package academy;

import academy.app.Application;
import academy.models.GameCategory;
import academy.models.GameDifficulty;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import static java.util.Map.entry;

public class WordBank {
    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);

    private static final Map<GameCategory, List<String>> WORDS = Map.ofEntries(
        entry(GameCategory.GENERAL, List.of("окно", "волокно", "толокно", "дом", "дерево")),
        entry(GameCategory.ANIMALS, List.of("кот", "собака", "лисица", "енот")),
        entry(GameCategory.TECHNOLOGY, List.of("компьютер", "процессор", "алгоритм"))
    );

    private WordBank() {
    }

    public static String randomWord(GameCategory category) {
        var list = WORDS.getOrDefault(category, List.of());
        if (list.isEmpty()) {
            LOGGER.atInfo().log("Нет слов для категории: " + category);
            throw new IllegalStateException("Нет слов для категории: " + category);
        }
        int i = ThreadLocalRandom.current().nextInt(list.size());
        return list.get(i);
    }

    public static GameCategory randomCategory() {
        var cats = WORDS.keySet().stream().toList();
        int i = ThreadLocalRandom.current().nextInt(cats.size());
        return cats.get(i);
    }

    public static GameDifficulty randomDifficulty() {
        var diffs = GameDifficulty.values();
        int i = ThreadLocalRandom.current().nextInt(diffs.length);
        return diffs[i];
    }
}
