package academy;

import java.util.Scanner;

public class InteractiveMode implements GameMode{
    private final GameEngine engine;

    public InteractiveMode(GameEngine engine) {
        this.engine = engine;
    }
    @Override
    public void run() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.printf("Категория: %s, Сложность: %s%n", engine.getCategory(), engine.getDifficulty());
            while (!engine.isWon() && !engine.isLost()) {
                System.out.printf("Слово: %s   Ошибок осталось: %d%n", engine.maskedWord(), engine.missesLeft());
                System.out.print("Введите букву: ");
                String inp = sc.nextLine();
                if (inp == null || inp.isBlank()) continue;
                char ch = inp.trim().charAt(0);
                boolean hit = engine.applyGuess(ch);
                System.out.println(hit ? "Есть такая буква!" : "Мимо :(");
            }
            if (engine.isWon()) {
                System.out.printf("Победа! Слово: %s%n", engine.secret());
            } else {
                System.out.printf("Проигрыш. Слово было: %s%n", engine.secret());
            }
        }
    }
}
