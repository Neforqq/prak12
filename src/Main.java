import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║     СИСТЕМА ФІЛЬТРАЦІЇ ЛОГ-ФАЙЛІВ            ║");
        System.out.println("╚══════════════════════════════════════════════╝");

        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Згенерувати тестовий лог-файл");
            System.out.println("2. Відфільтрувати лог-файл");
            System.out.println("3. Вийти");
            System.out.print("Виберіть опцію (1-3): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    generateLogFile(scanner);
                    break;
                case "2":
                    filterLogFile(scanner);
                    break;
                case "3":
                    System.out.println("Дякуємо за використання програми!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }

    private static void generateLogFile(Scanner scanner) {
        System.out.print("Введіть назву файлу (наприклад, system.log): ");
        String filename = scanner.nextLine().trim();

        System.out.print("Введіть кількість рядків: ");
        try {
            int lines = Integer.parseInt(scanner.nextLine().trim());
            if (lines <= 0) {
                System.out.println("Кількість рядків повинна бути більше 0!");
                return;
            }
            LogFileGenerator.generate(filename, lines);
        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть коректне число!");
        }
    }

    private static void filterLogFile(Scanner scanner) {
        System.out.print("Введіть шлях до вхідного файлу: ");
        String sourceFile = scanner.nextLine().trim();

        File file = new File(sourceFile);
        if (!file.exists()) {
            System.out.println("Файл не знайдено: " + sourceFile);
            return;
        }

        System.out.print("Введіть шлях до вихідного файлу: ");
        String targetFile = scanner.nextLine().trim();

        System.out.println("\nДоступні рівні логування:");
        for (LogLevel level : LogLevel.values()) {
            System.out.println((level.ordinal() + 1) + ". " + level.getUkrainianName() +
                    " (" + level.getEnglishKeyword() + ")");
        }

        System.out.print("Виберіть рівень логування (1-5): ");
        try {
            int levelChoice = Integer.parseInt(scanner.nextLine().trim());
            if (levelChoice < 1 || levelChoice > LogLevel.values().length) {
                System.out.println("Невірний вибір рівня логування!");
                return;
            }

            LogLevel selectedLevel = LogLevel.values()[levelChoice - 1];
            SevereLogFilter filter = new SevereLogFilter();
            filter.filter(sourceFile, targetFile, selectedLevel);

        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть коректне число!");
        }
    }
}