package lesson4;

public interface Shape {
    double getArea();

    default double getPerimeter() {
        double[] sides = getSides();
        double sum = 0;
        for (double side : sides) {
            sum += side;
        }
        return sum;
    }

    default double[] getSides() {
        return new double[0];
    }

    String getFillColor();

    String getBorderColor();

    default void printInfo() {
        System.out.printf(
                "%s -> Периметр: %.2f, Площадь: %.2f, Цвет фона: %s, Цвет границ: %s%n",
                getClass().getSimpleName(),
                getPerimeter(),
                getArea(),
                getFillColor(),
                getBorderColor()
        );
    }
}
