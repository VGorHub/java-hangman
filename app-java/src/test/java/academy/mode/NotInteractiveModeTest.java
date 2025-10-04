package academy.mode;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.assertEquals;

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

    @ParameterizedTest()
    @CsvSource({
        "волокно, барахло, *оло**о;NEG",
        "hello, he, he***;NEG",
        "окно, окно, окно;POS",
        "сосна, сладкое, сос*а;NEG",
        "кот, пёс, ***;NEG",
        "JAVA, java, JAVA;POS",
        "Java, jam, Ja*a;NEG"
    })
    void runAndCheckOutput(String word, String userInput, String expected) {
        String out = runAndGetOutput(word, userInput);
        assertEquals(expected, out);
    }
}
