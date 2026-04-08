package ua.chnu.edu.patterns.strategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Конкретні стратегії як лямбди / method references.
 * У класичному ООП це були б окремі класи, що реалізують інтерфейс Strategy.
 */
public class Strategies {

    // Стратегія: сортування за зростанням (природній порядок)
    public static final SortStrategy ASCENDING = data -> {
        List<Integer> sorted = new ArrayList<>(data);
        sorted.sort(Comparator.naturalOrder());
        return sorted;
    };

    // Стратегія: сортування за спаданням
    public static final SortStrategy DESCENDING = data -> {
        List<Integer> sorted = new ArrayList<>(data);
        sorted.sort(Comparator.reverseOrder());
        return sorted;
    };

    // Стратегія: спочатку парні, потім непарні
    public static final SortStrategy EVEN_FIRST = data -> {
        List<Integer> sorted = new ArrayList<>(data);
        sorted.sort(Comparator.comparingInt(n -> n % 2 == 0 ? 0 : 1));
        return sorted;
    };

    // Стратегія: сортування за абсолютним значенням
    public static final SortStrategy BY_ABS = data -> {
        List<Integer> sorted = new ArrayList<>(data);
        sorted.sort(Comparator.comparingInt(Math::abs));
        return sorted;
    };

    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, -3, 8, 1, -7, 4, 2, -6);
        System.out.println("Вхідні дані: " + numbers);

        Sorter sorter = new Sorter(ASCENDING);
        System.out.println("За зростанням:        " + sorter.sort(numbers));

        sorter.setStrategy(DESCENDING);
        System.out.println("За спаданням:         " + sorter.sort(numbers));

        sorter.setStrategy(EVEN_FIRST);
        System.out.println("Спочатку парні:       " + sorter.sort(numbers));

        sorter.setStrategy(BY_ABS);
        System.out.println("За абсолютним знач.:  " + sorter.sort(numbers));

        // Стратегія прямо на місці — анонімна лямбда
        sorter.setStrategy(data -> {
            List<Integer> sorted = new ArrayList<>(data);
            sorted.sort(Comparator.comparing(String::valueOf));
            return sorted;
        });
        System.out.println("Лексикографічно:      " + sorter.sort(numbers));
    }
}
