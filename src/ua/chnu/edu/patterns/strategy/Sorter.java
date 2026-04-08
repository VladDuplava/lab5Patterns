package ua.chnu.edu.patterns.strategy;

import java.util.List;

/**
 * Контекст, який використовує стратегію сортування.
 * Стратегія передається через конструктор або метод — жодних підкласів.
 */
public class Sorter {
    private SortStrategy strategy;

    public Sorter(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }

    public List<Integer> sort(List<Integer> data) {
        return strategy.sort(data);
    }
}
