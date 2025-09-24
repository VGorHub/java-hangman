package academy;

public class WordProcessor {
    public String processGuess(String secretWord, char letter){

        return secretWord;
    }
    public static String compareWords(String word, String userInput){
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
