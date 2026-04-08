package ua.chnu.edu.patterns.factory;

public interface Shape {
    double area();
    double perimeter();
    String name();

    default void describe() {
        System.out.printf("%-10s | площа=%.2f | периметр=%.2f%n", name(), area(), perimeter());
    }
}

class Circle implements Shape {
    private final double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override public double area()      { return Math.PI * radius * radius; }
    @Override public double perimeter() { return 2 * Math.PI * radius; }
    @Override public String name()      { return "Коло"; }
}

class Square implements Shape {
    private final double side;

    public Square(double side) {
        this.side = side;
    }

    @Override public double area()      { return side * side; }
    @Override public double perimeter() { return 4 * side; }
    @Override public String name()      { return "Квадрат"; }
}

class EquilateralTriangle implements Shape {
    private final double side;

    public EquilateralTriangle(double side) {
        this.side = side;
    }

    @Override public double area()      { return (Math.sqrt(3) / 4) * side * side; }
    @Override public double perimeter() { return 3 * side; }
    @Override public String name()      { return "Трикутник"; }
}
