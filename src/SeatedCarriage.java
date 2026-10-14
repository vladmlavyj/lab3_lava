import java.util.Date;

public class SeatedCarriage extends Carriage {
    private boolean hasUsb;

    public SeatedCarriage() { super(); }

    public SeatedCarriage(int id, String model, String manufacturer,
                          int capacity, int maxSpeed, double weight,
                          Date releaseDate, double price, boolean hasUsb) {
        super(id, "Seated", model, manufacturer, capacity, maxSpeed, weight, releaseDate, price);
        this.hasUsb = hasUsb;
    }

    public boolean isHasUsb() { return hasUsb; }
    public void setHasUsb(boolean hasUsb) { this.hasUsb = hasUsb; }

    @Override public int getComfortLevel() { return 1; }

    @Override public String toString() { return super.toString() + ";" + hasUsb; }
}