public class Marsvin {
    private String name;
    private String race;
    private int foodWeight;

    public Marsvin(String name) {
        this.name = name;
        this.race = race;
        this.foodWeight = foodWeight;
    }

    public String getName() {
        return name;
    }

    public String getRace() {
        return race;
    }

    public int getFoodWeight() {
        return foodWeight;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setcolor(String color) {
        this.race = color;
    }

    public void setFoodWeight(int foodWeight) {
        this.foodWeight = foodWeight;
    }

    public void makeSound() {
        System.out.println("Bjef!");
    }
}
