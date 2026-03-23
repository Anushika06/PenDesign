package PenDesign;

public class Refill {
    private String color;
    private int inkLevel;

    public Refill(String color, int inkLevel) {
        this.color = color;
        this.inkLevel = inkLevel;
    }

    public void consume(int amount) {
        if (inkLevel < amount) {
            throw new RuntimeException("Ink finished!");
        }
        inkLevel -= amount;
    }

    public String getColor() {
        return color;
    }
}
