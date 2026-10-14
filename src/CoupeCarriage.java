import java.util.Date;

public class CoupeCarriage extends Carriage {
    private boolean hasAirConditioner;

    public CoupeCarriage() { super(); }

    public CoupeCarriage(int id, String model, String manufacturer,
                         int capacity, int maxSpeed, double weight,
                         Date releaseDate, double price, boolean hasAirConditioner) {
        super(id, "Coupe", model, manufacturer, capacity, maxSpeed, weight, releaseDate, price);
        this.hasAirConditioner = hasAirConditioner;
    }

    public boolean isHasAirConditioner() { return hasAirConditioner; }
    public void setHasAirConditioner(boolean hasAirConditioner) { this.hasAirConditioner = hasAirConditioner; }

    @Override public int getComfortLevel() { return hasAirConditioner ? 3 : 2; }

    @Override public String toString() { return super.toString() + ";" + hasAirConditioner; }
}