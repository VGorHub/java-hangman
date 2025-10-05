package academy.mode;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.*;
import academy.engine.GameEngine;
import academy.engine.InteractiveGameEngine;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InteractiveModeTest {

    private InputStream originalIn;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        originalIn = System.in;
        originalOut = System.out;
    }

    @AfterEach
    void tearDown() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    private String runWithInput(GameEngine engine, String consoleInput) throws Exception {
        ByteArrayInputStream in = new ByteArrayInputStream(consoleInput.getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        System.setIn(in);
        System.setOut(new PrintStream(out, true, "UTF-8"));

        new InteractiveMode(engine).run();

        return out.toString("UTF-8");
    }

    @Test
    void ignoresInvalidInput_thenAcceptsLetter_andWins() throws Exception {
        GameEngine engine = new InteractiveGameEngine("о", "letter", null, null, 4);

        String output = runWithInput(engine, "ab\n1\nо\n");

        assertThat(output).contains("Введите ОДНУ букву!");
        assertThat(output).contains("Есть такая буква!");
        assertThat(output).contains("Победа! Слово: о");
        assertThat(output).doesNotContain("Проигрыш");
    }

    @Test
    void showsProgressAndWinsAfterCorrectGuesses() throws Exception {
        GameEngine engine = new InteractiveGameEngine("окно", "есть в каждом доме", null, null, 4);

        String output = runWithInput(engine, "о\nк\nн\n");

        assertThat(output).contains("Слово: о**о");
        assertThat(output).contains("Слово: окно");
        assertThat(output).contains("Есть такая буква!");
        assertThat(output).contains("Победа! Слово: окно");
    }

    @Test
    void losesAfterMaxMisses() throws Exception {
        GameEngine engine = new InteractiveGameEngine("окно","есть в каждом доме", null, null, 4);

        String output = runWithInput(engine, "a\nb\nc\nd\n");

        assertThat(output).contains("4 / 4");
        assertThat(output).contains("Проигрыш. Слово было: окно");
        assertThat(output).contains("Мимо :(");
    }

    @Test
    void showsHintWhenRequested() throws Exception {
        GameEngine engine = new InteractiveGameEngine("бабушка", "близкий родственник", null, null, 6
        );

        String output = runWithInput(engine, "?\nб\nа\nб\nу\nш\nк\nа\n");

        assertThat(output).contains("Подсказка: близкий родственник");
        assertThat(output).contains("Победа! Слово: бабушка");
    }

}
