package lesson4;

public class Main {
    public static void main(String[] args) {
        // Задание 1: животные и бег/плавание
        Dog dogBobik = new Dog("Бобик");
        Dog dogRex = new Dog("Рекс");
        Cat catBarsik = new Cat("Барсик");
        Cat catMurzik = new Cat("Мурзик");
        Cat catSnezhok = new Cat("Снежок");

        dogBobik.run(150);
        dogBobik.swim(5);
        dogRex.run(600);
        catBarsik.run(250);
        catBarsik.swim(1);

        System.out.printf(
                "Создано: животных=%d, собак=%d, котов=%d%n",
                Animal.getAnimalCount(),
                Dog.getDogCount(),
                Cat.getCatCount()
        );

        // Миска и массив котов
        Bowl bowl = new Bowl(25);
        Cat[] cats = {catBarsik, catMurzik, catSnezhok};
        int[] portions = {15, 15, 10};

        for (int i = 0; i < cats.length; i++) {
            cats[i].eat(bowl, portions[i]);
        }

        bowl.addFood(20);
        cats[1].eat(bowl, 15);

        for (Cat cat : cats) {
            System.out.println(cat.getName() + " сыт: " + cat.isSatiety());
        }

        System.out.println("---");

        // Задание 2: фигуры
        Shape[] shapes = {
                new Circle(5, "Жёлтый", "Чёрный"),
                new Rectangle(4, 6, "Синий", "Тёмно-синий"),
                new Triangle(3, 4, 5, "Зелёный", "Красный")
        };

        for (Shape shape : shapes) {
            shape.printInfo();
        }
    }
}
