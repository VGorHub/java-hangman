package academy;

import academy.mode.NotInteractiveMode;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;
class NotInteractiveModeTest {
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    void setUp() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    private String runAndGetOutput(String word, String userInput) {
        new NotInteractiveMode(word, userInput).run();
        return outContent.toString().trim();
    }
    @Test
    void whenWordsEqual_thenPOS() {
        String out = runAndGetOutput("волокно", "барахло");
        assertEquals("*оло**о;NEG", out);
    }

    @Test
    void whenUserInputShorter_thenMissingCharsMasked() {
        String out = runAndGetOutput("hello", "he");
        assertEquals("he***;NEG", out);
    }
}
