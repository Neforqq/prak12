import java.io.*;
import java.util.Scanner;
public class SevereLogFilter implements LogFilter {

    @Override
    public void filter(String source_file, String target_file, LogLevel level) {
        int totalLines = 0;
        int filteredLines = 0;

        try (FileReader fileReader = new FileReader(source_file);
             BufferedReader bufferedReader = new BufferedReader(fileReader);
             Scanner scanner = new Scanner(bufferedReader);

             FileWriter fileWriter = new FileWriter(target_file);
             BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
             PrintWriter printWriter = new PrintWriter(bufferedWriter)) {

            System.out.println("Починаємо фільтрацію файлу: " + source_file);
            System.out.println("Рівень логування: " + level.getUkrainianName());
            System.out.println("Результат у файлі: " + target_file);
            System.out.println("=".repeat(60));

            String keyword = level.getEnglishKeyword();

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                totalLines++;

                if (line.contains(keyword)) {
                    printWriter.println(line);
                    filteredLines++;

                    if (filteredLines % 1000 == 0) {
                        System.out.printf("Знайдено %d рядків (оброблено %d)...%n",
                                filteredLines, totalLines);
                    }
                }

                if (totalLines % 100000 == 0) {
                    System.out.printf("Оброблено %d рядків...%n", totalLines);
                }
            }

            System.out.println("=".repeat(60));
            System.out.println("Фільтрацію завершено!");
            System.out.println("Всього оброблено рядків: " + totalLines);
            System.out.println("Відфільтровано рядків: " + filteredLines);

        } catch (FileNotFoundException e) {
            System.err.println("Помилка: Файл не знайдено - " + source_file);
        } catch (IOException e) {
            System.err.println("Помилка вводу/виводу при обробці файлу");
        }
    }
}