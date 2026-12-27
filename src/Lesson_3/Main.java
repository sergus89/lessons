package Lesson_3;

public class Main {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Кофемашина Barista Pro", "12.04.2025", "Breville", "Australia", 699, false);
        productsArray[1] = new Product("Велосипед Gravel 500", "08.03.2025", "Decathlon", "France", 950, true);
        productsArray[2] = new Product("Рюкзак Transit 28L", "19.11.2024", "Bellroy", "Australia", 229, false);
        productsArray[3] = new Product("Настольная лампа Solis", "02.01.2025", "Artemide", "Italy", 310, true);
        productsArray[4] = new Product("Термос Trail 1L", "25.08.2024", "Hydro Flask", "China", 45, false);

        System.out.println("=== КАТАЛОГ ТОВАРОВ ===");
        for (Product product : productsArray) {
            product.printInfo();
        }

        Park park = new Park("Луна-парк \"Волна\"");

        park.addAttraction("Катапульта", "11:00 - 22:00", 600);
        park.addAttraction("Водный спуск", "10:00 - 20:00", 450);
        park.addAttraction("Зеркальный лабиринт", "12:00 - 21:00", 300);

        System.out.println("=== АТТРАКЦИОНЫ ===");
        park.printInfo();
    }
}
