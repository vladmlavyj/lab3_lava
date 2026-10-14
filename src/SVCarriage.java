import java.util.Date;

public class SVCarriage extends Carriage {
    private boolean hasShower;

    public SVCarriage() { super(); }

    public SVCarriage(int id, String model, String manufacturer,
                      int capacity, int maxSpeed, double weight,
                      Date releaseDate, double price, boolean hasShower) {
        super(id, "SV", model, manufacturer, capacity, maxSpeed, weight, releaseDate, price);
        this.hasShower = hasShower;
    }

    public boolean isHasShower() { return hasShower; }
    public void setHasShower(boolean hasShower) { this.hasShower = hasShower; }

    @Override public int getComfortLevel() { return hasShower ? 5 : 4; }

    @Override public String toString() { return super.toString() + ";" + hasShower; }
}