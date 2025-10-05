package academy.cli;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.lang.reflect.Field;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HangmanAsciiTest {
    private static String[] stages;

    @BeforeAll
    static void initStages() throws Exception {
        Field f = HangmanAscii.class.getDeclaredField("STAGES");
        f.setAccessible(true);
        stages = (String[]) f.get(null);
    }

    @ParameterizedTest()
    @CsvSource({
        "0, 6, 0",
        "-3, 6, 0",
        "6, 6, 6",
        "10, 6, 6",
        "1, 6, 1",
        "2, 6, 2",
        "3, 6, 3",
        "4, 6, 4",
        "5, 6, 5",
        "0, 4, 0",
        "1, 4, 2",
        "2, 4, 3",
        "3, 4, 5",
        "4, 4, 6"
    })
    void stageMapsToExpectedAscii(int misses, int maxMisses, int expectedIndex) {
        String expected = stages[expectedIndex];
        String actual = HangmanAscii.stage(misses, maxMisses);
        assertEquals(expected, actual);
    }
}
