package academy.app;

import academy.cli.ConsoleChooser;
import academy.models.GameCategory;
import academy.models.GameDifficulty;
import academy.engine.GameEngine;
import academy.mode.GameMode;
import academy.engine.InteractiveGameEngine;
import academy.mode.InteractiveMode;
import academy.mode.NotInteractiveMode;
import academy.words.MapSetWordBank;
import academy.words.WordBank;
import academy.words.YamlWordBank;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.function.Predicate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;
import static java.util.Objects.nonNull;

@Command(name = "Application Example", version = "Example 1.0", mixinStandardHelpOptions = true)
public class Application implements Runnable {

    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);
    private static final ObjectReader YAML_READER =
        new ObjectMapper(new YAMLFactory()).findAndRegisterModules().reader();
    private static final Predicate<String[]> IS_TESTING_MODE = words -> nonNull(words) && words.length == 2;

    @Option(
        names = {"-s", "--font-size"},
        description = "Font size")
    int fontSize;

    @Parameters(
        paramLabel = "<word>",
        description = "Words pair for testing mode")
    private String[] words;

    @Option(
        names = {"-c", "--config"},
        description = "Path to YAML config file")
    private File configPath;

    @Option(
        names = {"-w", "--word-bank"},
        description = "Path to YAML word bank file"
    )
    private File wordBankPath;

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Application()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public void run() {
        try {

            AppConfig config = loadConfig();
            LOGGER.atInfo().addKeyValue("config", config).log("Config content");

            // ... logic
            if (IS_TESTING_MODE.test(config.words())) {
                LOGGER.atInfo().log("Non-interactive testing mode enabled");
                GameMode mode = new NotInteractiveMode(config.words()[0], config.words()[1]);
                mode.run();
            } else {
                LOGGER.atInfo().log("Interactive mode enabled");

                WordBank wordBank = initWordBank();
                GameEngine engine = initGameEngine(wordBank);
                new InteractiveMode(engine).run();
            }
        } catch (Exception e) {
            System.out.println("Произошла непредвиденная ошибка, завершение программы!");
            System.exit(0);
        }
    }

    private AppConfig loadConfig() {
        // fill with cli options
        if (configPath == null) return new AppConfig(fontSize, words);

        // use config file if provided
        try {
            return YAML_READER.readValue(configPath, AppConfig.class);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private WordBank initWordBank() {
        if (wordBankPath != null) {
            if (!wordBankPath.exists() || !wordBankPath.isFile()) {
                LOGGER.error("Указанный YAML файл не найден или путь не является файлом: {}",
                    wordBankPath.getAbsolutePath());
                LOGGER.warn("Используем встроенный словарь по умолчанию.");
                return new MapSetWordBank();
            }
            try {
                return new YamlWordBank(wordBankPath);
            } catch (Exception e) {
                LOGGER.error("Ошибка при чтении YAML словаря: {}", e.getMessage());
                LOGGER.warn("Используем встроенный словарь по умолчанию.");
                return new MapSetWordBank();
            }
        }
        return new MapSetWordBank();
    }

    private GameEngine initGameEngine(WordBank wordBank) {
        ConsoleChooser chooser = new ConsoleChooser();
        GameCategory category = chooser.choose("Выберите категорию:", GameCategory.values());
        GameDifficulty difficulty = chooser.choose("Выберите сложность:", GameDifficulty.values());

        String secret = wordBank.randomWord(category);
        String hint = wordBank.hintFor(secret);

        return new InteractiveGameEngine(secret, hint, difficulty, category, difficulty.maxMisses());
    }
}
