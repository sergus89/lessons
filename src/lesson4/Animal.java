package lesson4;

public class Animal {
    protected String name;
    protected int maxRunDistance;
    protected int maxSwimDistance;

    private static int animalCount = 0;

    public Animal(String name, int maxRunDistance, int maxSwimDistance) {
        this.name = name;
        this.maxRunDistance = maxRunDistance;
        this.maxSwimDistance = maxSwimDistance;
        animalCount++;
    }

    public String getName() {
        return name;
    }

    public static int getAnimalCount() {
        return animalCount;
    }

    public void run(int distance) {
        if (distance < 0) {
            System.out.println(name + " не может пробежать отрицательную дистанцию.");
            return;
        }
        if (distance <= maxRunDistance) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не смог пробежать " + distance + " м. (лимит: " + maxRunDistance + " м.)");
        }
    }

    public void swim(int distance) {
        if (distance < 0) {
            System.out.println(name + " не может проплыть отрицательную дистанцию.");
            return;
        }
        if (maxSwimDistance <= 0) {
            System.out.println(name + " не умеет плавать.");
            return;
        }
        if (distance <= maxSwimDistance) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не смог проплыть " + distance + " м. (лимит: " + maxSwimDistance + " м.)");
        }
    }
}

