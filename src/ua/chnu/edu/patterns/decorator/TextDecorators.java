package ua.chnu.edu.patterns.decorator;

import java.util.function.Function;

/**
 * Патерн Декоратор (Decorator) у функціональному стилі.
 *
 * Замість обгортання об'єктів у класи-декоратори — композиція функцій.
 * Декоратор — це просто Function<String, String> або UnaryOperator<String>.
 */
public class TextDecorators {

    // Базові декоратори як статичні функції
    public static Function<String, String> uppercase() {
        return String::toUpperCase;
    }

    public static Function<String, String> trim() {
        return String::strip;
    }

    public static Function<String, String> addExclamation() {
        return text -> text + "!";
    }

    public static Function<String, String> surround(String left, String right) {
        return text -> left + text + right;
    }

    public static Function<String, String> repeat(int times) {
        return text -> (text + " ").repeat(times).strip();
    }

    public static Function<String, String> addPrefix(String prefix) {
        return text -> prefix + text;
    }

    public static Function<String, String> addSuffix(String suffix) {
        return text -> text + suffix;
    }

    public static Function<String, String> replace(String from, String to) {
        return text -> text.replace(from, to);
    }

    /**
     * Комбінування декораторів через andThen — аналог вкладених обгорток у ООП.
     */
    public static <T> Function<T, T> compose(Function<T, T>... decorators) {
        Function<T, T> result = Function.identity();
        for (Function<T, T> d : decorators) {
            result = result.andThen(d);
        }
        return result;
    }

    @SuppressWarnings("unchecked")
    public static void main(String[] args) {
        System.out.println("=== Декоратор (функціональний стиль) ===\n");

        String text = "  привіт, світ  ";
        System.out.println("Вхідний текст: [" + text + "]");

        // Поодинокі декоратори
        System.out.println("Trim:          [" + trim().apply(text) + "]");
        System.out.println("Uppercase:     [" + uppercase().apply(text) + "]");

        // Ланцюжок через andThen — читається зліва направо
        Function<String, String> pipeline = trim()
                .andThen(uppercase())
                .andThen(surround("«", "»"))
                .andThen(addExclamation());

        System.out.println("Pipeline:      [" + pipeline.apply(text) + "]");

        // Утилітний compose
        Function<String, String> fancy = compose(
                trim(),
                replace(",", " |"),
                uppercase(),
                addPrefix(">>> "),
                addSuffix(" <<<")
        );

        System.out.println("Fancy:         [" + fancy.apply(text) + "]");

        // Декоратори для чисел
        System.out.println("\n--- Числові декоратори ---");
        Function<Integer, Integer> doubleIt   = n -> n * 2;
        Function<Integer, Integer> addTen     = n -> n + 10;
        Function<Integer, Integer> squared    = n -> n * n;

        Function<Integer, Integer> numPipeline = doubleIt.andThen(addTen).andThen(squared);
        int num = 3;
        System.out.printf("(%d * 2 + 10)^2 = %d%n", num, numPipeline.apply(num));
    }
}
