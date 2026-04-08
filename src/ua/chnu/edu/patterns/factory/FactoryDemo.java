package ua.chnu.edu.patterns.factory;

import java.util.List;
import java.util.Map;

/**
 * Демонстрація фабричного методу у функціональному стилі.
 *
 * Фабрики зберігаються як значення у Map — жодних підкласів Creator.
 * Вибір фабрики відбувається динамічно за рядком-ключем.
 */
public class FactoryDemo {

    // Реєстр фабрик — замінює if/else або switch
    private static final Map<String, ShapeFactory<?>> REGISTRY = Map.of(
            "circle",   Circle::new,
            "square",   Square::new,
            "triangle", EquilateralTriangle::new
    );

    public static Shape create(String type, double size) {
        ShapeFactory<?> factory = REGISTRY.get(type.toLowerCase());
        if (factory == null) {
            throw new IllegalArgumentException("Невідомий тип фігури: " + type);
        }
        return factory.create(size);
    }

    public static void main(String[] args) {
        System.out.println("=== Фабричний метод (функціональний стиль) ===\n");

        // Використання реєстру фабрик
        List.of("circle", "square", "triangle").forEach(type -> {
            Shape shape = create(type, 5.0);
            shape.describe();
        });

        System.out.println();

        // Фабрики як лямбди — передаємо в метод
        printShapeInfo(Circle::new, 3.0);
        printShapeInfo(Square::new, 4.0);
        printShapeInfo(size -> new EquilateralTriangle(size * 2), 2.5);
    }

    // Метод приймає фабрику як параметр — поліморфізм через функцію
    private static void printShapeInfo(ShapeFactory<?> factory, double size) {
        factory.create(size).describe();
    }
}
