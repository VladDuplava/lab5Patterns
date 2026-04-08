package ua.chnu.edu.patterns.factory;

/**
 * Патерн Фабричний Метод (Factory Method) у функціональному стилі.
 *
 * Замість абстрактного класу з фабричним методом — функціональний інтерфейс-фабрика.
 * Supplier<T> або власний @FunctionalInterface можна передавати як параметр.
 */
@FunctionalInterface
public interface ShapeFactory<T extends Shape> {
    T create(double size);
}
