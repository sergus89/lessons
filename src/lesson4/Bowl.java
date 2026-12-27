package lesson4;

public class Bowl {
    private int food;

    public Bowl(int food) {
        this.food = Math.max(0, food);
    }

    public int getFood() {
        return food;
    }

    public void addFood(int amount) {
        if (amount <= 0) {
            System.out.println("Нельзя добавить " + amount + " еды в миску.");
            return;
        }
        food += amount;
        System.out.println("В миску добавили " + amount + " еды. Теперь там: " + food);
    }

    public boolean decreaseFood(int amount) {
        if (amount <= 0 || food < amount) {
            return false;
        }
        food -= amount;
        return true;
    }
}
