package academy;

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
        names = {"--category"},
        description = "Категория игры: ${COMPLETION-CANDIDATES}")
    private GameCategory category;

    @Option(
        names = {"--difficulty"},
        description = "Сложность игры: ${COMPLETION-CANDIDATES}")
    private GameDifficulty difficulty;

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

                GameDifficulty pickedDifficulty = (difficulty != null) ? difficulty : WordBank.randomDifficulty();
                GameCategory pickedCategory = (category != null) ? category : WordBank.randomCategory();
                String secret = WordBank.randomWord(pickedCategory);

                GameEngine engine = new InteractiveGameEngine(secret, pickedDifficulty, pickedCategory, pickedDifficulty.maxMisses());
                GameMode mode = new InteractiveMode(engine);
                mode.run();
            }
        }catch (Exception e){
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

}
