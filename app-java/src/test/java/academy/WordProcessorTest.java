package academy;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class WordProcessorTest {

    @Test
    void compareWords_returnPos_whenEquals(){
        assertThat(WordProcessor.compareWords("окно","окно")).isEqualTo("окно;POS");
    }

    @Test
    void compareWords_returnNeg_whenDifferent(){
        assertThat(WordProcessor.compareWords("волокно","толокно")).isEqualTo("*олокно;NEG");
    }
}
