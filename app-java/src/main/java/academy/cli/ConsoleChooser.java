package academy.cli;

import java.util.Random;
import java.util.Scanner;

public class ConsoleChooser {

    private final Scanner scanner = new Scanner(System.in);
    private final Random rnd = new Random();

    public <E extends Enum<E>> E choose(String title, E[] values) {
        System.out.println(title);
        for (int i = 0; i < values.length; i++) {
            System.out.printf("%d) %s%n", i + 1, values[i].name());
        }
        System.out.print("Ваш выбор (Enter — случайно): ");
        String line = scanner.nextLine().trim();
        if (line.isEmpty()) {
            return values[rnd.nextInt(values.length)];
        }
        try {
            int n = Integer.parseInt(line);
            if (n < 1 || n > values.length) {
                System.out.println("Нужно число от 1 до " + values.length + ". Попробуйте снова.");
                return choose(title, values);
            }
            return values[n - 1];
        } catch (NumberFormatException e) {
            System.out.println("Введите номер. Попробуйте снова.");
            return choose(title, values);
        }
    }
}
