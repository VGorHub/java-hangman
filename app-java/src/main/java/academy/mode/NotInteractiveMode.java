package academy.mode;

import academy.models.CompareResultType;
import java.util.HashSet;

public class NotInteractiveMode implements GameMode {
    private final String word;
    private final String userInput;

    public NotInteractiveMode(String word, String userInput) {
        this.word = word;
        this.userInput = userInput;
    }

    @Override
    public void run() {
        String result = compareWords(word, userInput);
        System.out.println(result);
    }

    private String compareWords(String word, String userInput) {
        if (word.equalsIgnoreCase(userInput)) {
            return word + ";" + CompareResultType.POS.toString();
        }
        String in = userInput.toLowerCase();
        HashSet<Character> chars = new HashSet<>(in.length());
        for (int i = 0; i < in.length(); i++) {
            char lower = Character.toLowerCase(in.charAt(i));
            chars.add(lower);
        }

        StringBuilder sb = new StringBuilder(word.length());
        for (int i = 0; i < word.length(); i++) {
            char w = word.charAt(i);
            char lower = Character.toLowerCase(w);
            sb.append(chars.contains(lower) ? w : '*');
        }
        return sb + ";" + CompareResultType.NEG.toString();
    }
}
