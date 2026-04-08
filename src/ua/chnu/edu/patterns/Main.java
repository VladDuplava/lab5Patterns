package ua.chnu.edu.patterns;

import ua.chnu.edu.patterns.strategy.Strategies;
import ua.chnu.edu.patterns.factory.FactoryDemo;
import ua.chnu.edu.patterns.decorator.TextDecorators;
import ua.chnu.edu.patterns.executearound.ExecuteAround;

/**
 * Лабораторна робота №6 — Патерни проєктування у функціональному стилі (Java)
 */
public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("");
        System.out.println("  Лаб. робота №6: Патерни у функціональному стилі    ");
        System.out.println("\n");

        System.out.println(" 1. СТРАТЕГІЯ\n");
        Strategies.main(args);

        System.out.println("\n2. ФАБРИЧНИЙ МЕТОД\n");
        FactoryDemo.main(args);

        System.out.println("\n3. ДЕКОРАТОР \n");
        TextDecorators.main(args);

        System.out.println("\n4. НАВКОЛИШНЄ ВИКОНАННЯ \n");
        ExecuteAround.main(args);
    }
}
