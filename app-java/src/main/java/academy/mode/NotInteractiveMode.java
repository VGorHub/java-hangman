package academy.mode;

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

    private String compareWords(String word, String userInput){
        if (word.equals(userInput)){
            return word + ";POS";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < word.length();i++){
            char w = word.charAt(i);
            char a =  i < userInput.length() ? userInput.charAt(i) : '*';
            sb.append(w == a ? a : '*');
        }
        return sb + ";NEG";
    }
}
