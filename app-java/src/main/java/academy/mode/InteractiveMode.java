package academy.mode;

import academy.WordBank;
import academy.engine.GameEngine;
import academy.cli.HangmanAscii;

import java.util.Scanner;

public class InteractiveMode implements GameMode {
    private final GameEngine engine;
    private boolean hintUsed = false;

    public InteractiveMode(GameEngine engine) {
        this.engine = engine;
    }

    @Override
    public void run() {
        try (Scanner sc = new Scanner(System.in)) {
            final int totalChances = engine.missesLeft();
            render(totalChances);
            System.out.printf("Категория: %s, Сложность: %s%n", engine.getCategory(), engine.getDifficulty());
            while (!engine.isWon() && !engine.isLost()) {
                System.out.printf("Слово: %s   Ошибок осталось: %d%n", engine.maskedWord(), engine.missesLeft());
                System.out.println("Для подсказки введите '?'");
                System.out.print("Введите букву: ");
                String input = sc.nextLine();

                if ("?".equals(input)) {
                    if (hintUsed) {
                        System.out.println("\nПодсказка уже использована.\n");
                    } else {
                        String hint = WordBank.hintFor(engine.secret());
                        if (hint == null) {
                            System.out.println("\nПодсказка недоступна для этого слова.\n");
                        } else {
                            hintUsed = true;
                            System.out.println("\nПодсказка: " + hint +"\n");
                        }
                    }
                }
                if (input.length() != 1 || !Character.isLetter(input.charAt(0))) {
                    System.out.println("Введите ОДНУ букву!");
                    continue;
                }
                render(totalChances);
                char guess = input.trim().charAt(0);
                boolean hit = engine.applyGuess(guess);
                System.out.println(hit ? "Есть такая буква!" : "Мимо :(");
            }
            render(totalChances);
            if (engine.isWon()) {
                System.out.printf("Победа! Слово: %s%n", engine.secret());
            } else {
                System.out.printf("Проигрыш. Слово было: %s%n", engine.secret());
            }
        }
    }

    private void render(int totalChances) {
        clearScreen();

        int misses = totalChances - engine.missesLeft();

        System.out.println(HangmanAscii.stage(misses, totalChances));
        System.out.println("Слово: " + engine.maskedWord());
        System.out.println("Ошибок: " + misses + " / " + totalChances);
        System.out.println();
    }

    private static void clearScreen() {
        System.out.print("\u001b[H\u001b[2J");
        System.out.flush();
    }
}
