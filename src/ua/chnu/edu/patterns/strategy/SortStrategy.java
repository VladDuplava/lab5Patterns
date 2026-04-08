package ua.chnu.edu.patterns.strategy;

import java.util.List;

/**
 * Патерн Стратегія (Strategy) у функціональному стилі.
 *
 * Замість ієрархії класів використовуємо функціональний інтерфейс.
 * Стратегія — це просто функція List<Integer> -> List<Integer>.
 */
@FunctionalInterface
public interface SortStrategy {
    List<Integer> sort(List<Integer> data);
}
