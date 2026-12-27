package lesson4;

public class Cat extends Animal {
    private static int catCount = 0;
    private boolean satiety;

    public Cat(String name) {
        super(name, 200, 0);
        this.satiety = false;
        catCount++;
    }

    public static int getCatCount() {
        return catCount;
    }

    public boolean isSatiety() {
        return satiety;
    }

    public void eat(Bowl bowl, int amount) {
        if (bowl == null) {
            System.out.println(name + " не нашёл миску.");
            return;
        }
        if (bowl.decreaseFood(amount)) {
            satiety = true;
            System.out.println(name + " поел (" + amount + " еды).");
        } else {
            System.out.println(
                    name + " не стал есть: в миске не хватает еды (нужно " + amount + ", есть " + bowl.getFood() + ")."
            );
        }
    }
}
