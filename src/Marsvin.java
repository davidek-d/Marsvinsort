public class Marsvin {
    private String name;
    private String race;
    private int foodWeight;

    public Marsvin(String name, String race, int foodWeight) {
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

    public void setRace(String race) {
        this.race = race;
    }

    public void setFoodWeight(int foodWeight) {
        this.foodWeight = foodWeight;
    }

    public void makeSound() {
        System.out.println("Piv!");
    }

    @Override
    public String toString() {
        return name + " (" + race + ") - " + foodWeight + " g";
    }
}
