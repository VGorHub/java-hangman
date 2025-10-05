package academy.words;

import academy.models.GameCategory;
import academy.models.GameDifficulty;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;

import java.io.File;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class YamlWordBank implements WordBank {
    private final Map<GameCategory, List<String>> words = new EnumMap<>(GameCategory.class);
    private final Map<String, String> hints = new HashMap<>();
    private final Random rnd = ThreadLocalRandom.current();

    public YamlWordBank(File yamlFile) {
        loadFromYaml(yamlFile);
    }

    private void loadFromYaml(File file) {
        try {
            ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
            WordBankConfig config = mapper.readValue(file, WordBankConfig.class);
            if (config.categories != null) {
                for (var entry : config.categories.entrySet()) {
                    var list = new ArrayList<String>();
                    for (var we : entry.getValue()) {
                        list.add(we.word);
                        if (we.hint != null) hints.put(we.word.toLowerCase(), we.hint);
                    }
                    words.put(entry.getKey(), list);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки словаря из YAML: " + e.getMessage(), e);
        }
    }

    @Override
    public String randomWord(GameCategory category) {
        var list = words.getOrDefault(category, List.of());
        if (list.isEmpty()) throw new IllegalStateException("Нет слов для категории: " + category);
        return list.get(rnd.nextInt(list.size()));
    }

    @Override
    public GameCategory randomCategory() {
        var cats = words.keySet().stream().toList();
        return cats.get(rnd.nextInt(cats.size()));
    }

    @Override
    public GameDifficulty randomDifficulty() {
        var diffs = GameDifficulty.values();
        return diffs[rnd.nextInt(diffs.length)];
    }

    @Override
    public String hintFor(String word) {
        return hints.get(word.toLowerCase());
    }

    public static class WordBankConfig {
        public Map<GameCategory, List<WordEntry>> categories;

        public static class WordEntry {
            public String word;
            public String hint;
        }
    }
}
