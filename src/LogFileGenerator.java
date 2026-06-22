import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class LogFileGenerator {
    private static final String[] MODULES = {
            "AuthService", "DatabaseModule", "NetworkManager",
            "UserInterface", "SecurityModule", "PaymentSystem"
    };

    private static final String[] MESSAGES = {
            "Користувач успішно авторизований",
            "Помилка підключення до бази даних",
            "Мережевий запит виконано успішно",
            "Виявлено підозрілу активність",
            "Створено новий запис у базі даних",
            "Помилка валідації даних",
            "Система працює в штатному режимі",
            "Перевищено ліміт спроб входу",
            "Оновлення програмного забезпечення",
            "Відмова в обслуговуванні запиту",
            "Кеш успішно очищено",
            "Критична помилка системи безпеки",
            "Завершення сеансу користувача",
            "Виявлено нестачу пам'яті",
            "Резервне копіювання завершено"
    };

    public static void generate(String filename, int numberOfLines) {
        Random random = new Random();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
        LocalDateTime startTime = LocalDateTime.of(2024, 1, 1, 0, 0, 0);

        try (FileWriter fileWriter = new FileWriter(filename);
             BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
             PrintWriter printWriter = new PrintWriter(bufferedWriter)) {

            System.out.println("Генеруємо лог-файл: " + filename);

            double[] probabilities = {0.05, 0.15, 0.20, 0.40, 0.20};

            for (int i = 0; i < numberOfLines; i++) {
                long id = 1000000L + i;

                LocalDateTime timestamp = startTime.plusSeconds(i * 30 + random.nextInt(60));
                String timeStr = timestamp.format(dtf) + " UTC";

                LogLevel level = selectLogLevel(random, probabilities);
                String module = MODULES[random.nextInt(MODULES.length)];
                String message = MESSAGES[random.nextInt(MESSAGES.length)];

                String logLine = String.format("%d %s %s %s %s",
                        id, timeStr, level.getEnglishKeyword(), module, message);

                printWriter.println(logLine);
            }

            System.out.println("Генерацію завершено! Файл створено: " + filename);

        } catch (IOException e) {
            System.err.println("Помилка при генерації файлу: " + e.getMessage());
        }
    }

    private static LogLevel selectLogLevel(Random random, double[] probabilities) {
        double p = random.nextDouble();
        double cumulativeProbability = 0.0;

        for (int i = 0; i < probabilities.length; i++) {
            cumulativeProbability += probabilities[i];
            if (p <= cumulativeProbability) {
                return LogLevel.values()[i];
            }
        }

        return LogLevel.INFO;
    }
}