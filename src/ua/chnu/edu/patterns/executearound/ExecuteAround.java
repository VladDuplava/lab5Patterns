package ua.chnu.edu.patterns.executearound;

import java.io.*;
import java.nio.file.*;
import java.util.function.*;

/**
 * Патерн "Навколишнє виконання" (Execute Around).
 *
 * Ідея: повторюваний інфраструктурний код (відкрити ресурс → зробити щось → закрити)
 * виноситься в метод-обгортку, а змінна частина передається як лямбда.
 *
 * До: відкриття/закриття ресурсу дублювалось у кожному методі.
 * Після: один метод-обгортка + лямбда з корисним кодом.
 */
public class ExecuteAround {

    // ---- 1. Робота з файлами ----

    @FunctionalInterface
    public interface FileProcessor<T> {
        T process(BufferedReader reader) throws IOException;
    }

    /**
     * Обгортка: відкриває файл, виконує лямбду, закриває файл.
     * Споживач не знає нічого про відкриття/закриття.
     */
    public static <T> T withFile(String path, FileProcessor<T> processor) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(Path.of(path))) {
            return processor.process(reader);
        }
    }

    // ---- 2. Транзакції (імітація) ----

    public static void withTransaction(Runnable work) {
        System.out.println("  [TX] BEGIN");
        try {
            work.run();
            System.out.println("  [TX] COMMIT");
        } catch (Exception e) {
            System.out.println("  [TX] ROLLBACK: " + e.getMessage());
        }
    }

    // ---- 3. Вимірювання часу ----

    public static <T> T timed(String label, Supplier<T> work) {
        long start = System.nanoTime();
        T result = work.get();
        long ms = (System.nanoTime() - start) / 1_000_000;
        System.out.printf("  [TIMER] %s зайняло %d мс%n", label, ms);
        return result;
    }

    public static void timed(String label, Runnable work) {
        timed(label, () -> { work.run(); return null; });
    }

    // ---- 4. Логування ----

    public static <T> T withLogging(String operation, Supplier<T> work) {
        System.out.println("  [LOG] Початок: " + operation);
        try {
            T result = work.get();
            System.out.println("  [LOG] Успішно: " + operation + " → " + result);
            return result;
        } catch (Exception e) {
            System.out.println("  [LOG] Помилка: " + operation + " → " + e.getMessage());
            throw e;
        }
    }

    // ---- 5. Lock (mutual exclusion) ----

    private static volatile boolean locked = false;

    public static void withLock(Runnable work) {
        System.out.println("  [LOCK] Захоплюю блокування");
        locked = true;
        try {
            work.run();
        } finally {
            locked = false;
            System.out.println("  [LOCK] Звільняю блокування");
        }
    }

    // ---- Демонстрація ----

    public static void main(String[] args) throws IOException {
        System.out.println("=== Execute Around (Навколишнє виконання) ===\n");

        // 1. Транзакція — успішна
        System.out.println("1. Транзакція (успіх):");
        withTransaction(() -> {
            System.out.println("     Збереження запису...");
            System.out.println("     Оновлення індексу...");
        });

        // 2. Транзакція — з помилкою
        System.out.println("\n2. Транзакція (помилка):");
        withTransaction(() -> {
            System.out.println("     Починаю операцію...");
            throw new RuntimeException("Порушення унікальності ключа");
        });

        // 3. Вимірювання часу
        System.out.println("\n3. Вимірювання часу:");
        long sum = timed("Сума 1..10M", () -> {
            long s = 0;
            for (long i = 1; i <= 10_000_000; i++) s += i;
            return s;
        });
        System.out.println("  Результат: " + sum);

        // 4. Логування
        System.out.println("\n4. Логування операції:");
        String upper = withLogging("toUpperCase", () -> "hello world".toUpperCase());

        // 5. Блокування
        System.out.println("\n5. Блокування (Lock):");
        withLock(() -> {
            System.out.println("     Критична секція виконується...");
            System.out.println("     locked = " + locked);
        });
        System.out.println("     Після блоку: locked = " + locked);

        // 6. Файловий приклад (тимчасовий файл)
        System.out.println("\n6. Читання файлу:");
        Path tmp = Files.createTempFile("lab6", ".txt");
        Files.writeString(tmp, "рядок перший\nрядок другий\nрядок третій");

        long lineCount = withFile(tmp.toString(), reader -> reader.lines().count());
        String firstLine = withFile(tmp.toString(), reader -> reader.readLine());

        System.out.println("  Кількість рядків: " + lineCount);
        System.out.println("  Перший рядок:     " + firstLine);
        Files.delete(tmp);
    }
}
